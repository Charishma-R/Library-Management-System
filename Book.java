package com.library;

public class Book {
    
    private int id;
    private String title;
    private String author;
    private String category;
    private int quantity;
    private int available;
    
    // Constructor
    public Book(String title, String author, String category, int quantity, int available) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.quantity = quantity;
        this.available = available;
    }
    
    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public int getAvailable() { return available; }
    
    // Setters
    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setCategory(String category) { this.category = category; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setAvailable(int available) { this.available = available; }
}