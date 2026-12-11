package com.example.praktikum7.model;

public class Book {
    private int bookId;
    private String title;
    private String writer;
    private double price;
    private int stock;

    public Book(int bookId, String title, String writer, int price, int stock) {
        this.bookId = bookId;
        this.title = title;
        this.writer = writer;
        this.price = price;
        this.stock = stock;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getWriter() {
        return writer;
    }

    public void setWriter(String writer) {
        this.writer = writer;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
