package com.library;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        LibraryDAO dao = new LibraryDAO();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book by Title");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();
                    Book b = new Book(title, author, category, quantity, quantity);
                    dao.addBook(b);
                    break;

                case 2:
                    System.out.println("\n--- All Books ---");
                    List<Book> list = dao.getAllBooks();
                    if (list.isEmpty()) {
                        System.out.println("No books found!");
                    } else {
                        for (Book bk : list) {
                            System.out.println("ID: " + bk.getId() +
                                    " | Title: " + bk.getTitle() +
                                    " | Author: " + bk.getAuthor() +
                                    " | Category: " + bk.getCategory() +
                                    " | Quantity: " + bk.getQuantity() +
                                    " | Available: " + bk.getAvailable());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to Issue: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String studentName = sc.nextLine();
                    System.out.print("Enter Student Email: ");
                    String studentEmail = sc.nextLine();
                    dao.issueBook(bookId, studentName, studentEmail);
                    break;

                case 4:
                    System.out.print("Enter Issue ID to Return: ");
                    int issueId = sc.nextInt();
                    dao.returnBook(issueId);
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Enter Book Title to Search: ");
                    String searchTitle = sc.nextLine();
                    List<Book> searchList = dao.searchByTitle(searchTitle);
                    if (!searchList.isEmpty()) {
                        System.out.println("\n--- Books Found ---");
                        for (Book bk : searchList) {
                            System.out.println("ID: " + bk.getId() +
                                    " | Title: " + bk.getTitle() +
                                    " | Author: " + bk.getAuthor() +
                                    " | Available: " + bk.getAvailable());
                        }
                    }
                    break;

                case 6:
                    System.out.print("Enter Book ID to Delete: ");
                    int deleteId = sc.nextInt();
                    dao.deleteBook(deleteId);
                    break;

                case 7:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1-7");
            }

        } while (choice != 7);

        sc.close();
    }
}