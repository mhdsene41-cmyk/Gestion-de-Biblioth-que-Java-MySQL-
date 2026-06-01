package com.library.model;

public class Book {
    private int id;
    private String title;
    private String author;
    private String isbn;
    private boolean available;

    public Book(int id, String title, String author, String isbn, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = available;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public boolean isAvailable() { return available; }
    
    @Override
    public String toString() {
        return String.format("[%d] %s - %s (ISBN: %s) - %s", 
            id, title, author, isbn, available ? "Disponible" : "Emprunté");
    }
}
