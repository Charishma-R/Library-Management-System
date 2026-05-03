package com.library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LibraryDAO {

    // ADD BOOK
    public void addBook(Book b) {
        try {
            Connection con = DatabaseConnection.getConnection();
            String query = "INSERT INTO books (title, author, category, quantity, available) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, b.getTitle());
            ps.setString(2, b.getAuthor());
            ps.setString(3, b.getCategory());
            ps.setInt(4, b.getQuantity());
            ps.setInt(5, b.getAvailable());
            ps.executeUpdate();
            System.out.println("Book Added Successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // VIEW ALL BOOKS
    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();
        try {
            Connection con = DatabaseConnection.getConnection();
            String query = "SELECT * FROM books";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Book b = new Book(
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getInt("quantity"),
                    rs.getInt("available")
                );
                b.setId(rs.getInt("id"));
                list.add(b);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    // ISSUE BOOK
    public void issueBook(int bookId, String studentName, String studentEmail) {
        try {
            Connection con = DatabaseConnection.getConnection();

            // Check if book is available
            String checkQuery = "SELECT available FROM books WHERE id=?";
            PreparedStatement checkPs = con.prepareStatement(checkQuery);
            checkPs.setInt(1, bookId);
            ResultSet rs = checkPs.executeQuery();

            if (rs.next() && rs.getInt("available") > 0) {
                // Insert into issued_books
                String issueQuery = "INSERT INTO issued_books (book_id, student_name, student_email, issue_date, status) VALUES (?, ?, ?, CURDATE(), 'Issued')";
                PreparedStatement issuePs = con.prepareStatement(issueQuery);
                issuePs.setInt(1, bookId);
                issuePs.setString(2, studentName);
                issuePs.setString(3, studentEmail);
                issuePs.executeUpdate();

                // Update available count
                String updateQuery = "UPDATE books SET available = available - 1 WHERE id=?";
                PreparedStatement updatePs = con.prepareStatement(updateQuery);
                updatePs.setInt(1, bookId);
                updatePs.executeUpdate();

                System.out.println("Book Issued Successfully!");
            } else {
                System.out.println("Sorry! Book is not available!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // RETURN BOOK
    public void returnBook(int issueId) {
        try {
            Connection con = DatabaseConnection.getConnection();

            // Get book_id from issued_books
            String getQuery = "SELECT book_id FROM issued_books WHERE id=?";
            PreparedStatement getPs = con.prepareStatement(getQuery);
            getPs.setInt(1, issueId);
            ResultSet rs = getPs.executeQuery();

            if (rs.next()) {
                int bookId = rs.getInt("book_id");

                // Update issued_books status
                String returnQuery = "UPDATE issued_books SET return_date=CURDATE(), status='Returned' WHERE id=?";
                PreparedStatement returnPs = con.prepareStatement(returnQuery);
                returnPs.setInt(1, issueId);
                returnPs.executeUpdate();

                // Update available count
                String updateQuery = "UPDATE books SET available = available + 1 WHERE id=?";
                PreparedStatement updatePs = con.prepareStatement(updateQuery);
                updatePs.setInt(1, bookId);
                updatePs.executeUpdate();

                System.out.println("Book Returned Successfully!");
            } else {
                System.out.println("Issue ID not found!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // SEARCH BY TITLE
    public List<Book> searchByTitle(String title) {
        List<Book> list = new ArrayList<>();
        try {
            Connection con = DatabaseConnection.getConnection();
            String query = "SELECT * FROM books WHERE title LIKE ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "%" + title + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Book b = new Book(
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getInt("quantity"),
                    rs.getInt("available")
                );
                b.setId(rs.getInt("id"));
                list.add(b);
            }
            if (list.isEmpty()) {
                System.out.println("No book found with title: " + title);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    // DELETE BOOK
    public void deleteBook(int id) {
        try {
            Connection con = DatabaseConnection.getConnection();
            String query = "DELETE FROM books WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Book Deleted Successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}