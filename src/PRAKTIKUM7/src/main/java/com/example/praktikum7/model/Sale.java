package com.example.praktikum7.model;

public class Sale {
    private int saleId;
    private int amount;
    private double price;
    private String date;

    private Customer customer;
    private Book book;

    public Sale(int saleId, int amount, double price, String date, Customer customer, Book book) {
        this.saleId = saleId;
        this.amount = amount;
        this.price = book.getPrice() * amount;
        this.date = date;
        this.customer = customer;
    }

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        this.saleId = saleId;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
