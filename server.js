const express = require('express');
const mysql = require('mysql2');
const path = require('path');

const app = express();
app.use(express.json());
app.use(express.static('public'));

// Database Connection
const db = mysql.createConnection({
    host: 'localhost',
    user: 'root',
    password: 'root',
    database: 'library_management'
});

db.connect((err) => {
    if (err) {
        console.log('Connection Failed:', err);
    } else {
        console.log('Database Connected Successfully!');
    }
});

// GET all books
app.get('/books', (req, res) => {
    db.query('SELECT * FROM books', (err, results) => {
        if (err) res.json({ error: err });
        else res.json(results);
    });
});

// ADD book
app.post('/books/add', (req, res) => {
    const { title, author, category, quantity } = req.body;
    db.query('INSERT INTO books (title, author, category, quantity, available) VALUES (?, ?, ?, ?, ?)',
        [title, author, category, quantity, quantity],
        (err, results) => {
            if (err) res.json({ error: err });
            else res.json({ message: 'Book Added Successfully!' });
        });
});

// DELETE book
app.delete('/books/delete/:id', (req, res) => {
    const id = req.params.id;
    // First delete issued records
    db.query('DELETE FROM issued_books WHERE book_id=?', [id], (err) => {
        if (err) {
            res.json({ message: 'Error deleting book!' });
        } else {
            // Then delete book
            db.query('DELETE FROM books WHERE id=?', [id], (err, results) => {
                if (err) {
                    res.json({ message: 'Error deleting book!' });
                } else {
                    res.json({ message: 'Book Deleted Successfully!' });
                }
            });
        }
    });
});

// ISSUE book
app.post('/books/issue', (req, res) => {
    const { book_id, student_name, student_email } = req.body;
    db.query('SELECT available FROM books WHERE id=?', [book_id], (err, results) => {
        if (results[0].available > 0) {
            db.query('INSERT INTO issued_books (book_id, student_name, student_email, issue_date, status) VALUES (?, ?, ?, CURDATE(), "Issued")',
                [book_id, student_name, student_email],
                (err) => {
                    db.query('UPDATE books SET available = available - 1 WHERE id=?', [book_id]);
                    res.json({ message: 'Book Issued Successfully!' });
                });
        } else {
            res.json({ message: 'Book not available!' });
        }
    });
});

// RETURN book
app.post('/books/return', (req, res) => {
    const { issue_id } = req.body;
    db.query('SELECT book_id FROM issued_books WHERE id=?', [issue_id], (err, results) => {
        if (results.length > 0) {
            const book_id = results[0].book_id;
            db.query('UPDATE issued_books SET return_date=CURDATE(), status="Returned" WHERE id=?', [issue_id]);
            db.query('UPDATE books SET available = available + 1 WHERE id=?', [book_id]);
            res.json({ message: 'Book Returned Successfully!' });
        } else {
            res.json({ message: 'Issue ID not found!' });
        }
    });
});

// SEARCH book by title
app.get('/books/search/:title', (req, res) => {
    const title = req.params.title;
    db.query('SELECT * FROM books WHERE title LIKE ?', [`%${title}%`], (err, results) => {
        if (err) res.json({ error: err });
        else res.json(results);
    });
});

// Start server
app.listen(3000, () => {
    console.log('Server running at http://localhost:3000');
});