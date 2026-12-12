package com.example.praktikum7.model;

import java.sql.Date;

public class Sale {
    private int saleId;
    private int quantity;
    private double total_price;
    private Date date;

    private int custId;
    private int bookId;

    public Sale(int saleId, int quantity, double total_price, Date date, int custId, int bookId) {
        this.saleId = saleId;
        this.quantity = quantity;
        this.total_price = total_price;
        this.date = date;
        this.custId = custId;
        this.bookId = bookId;
    }

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        this.saleId = saleId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotal_price() {
        return total_price;
    }

    public void setTotal_price(double total_price) {
        this.total_price = total_price;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getCustId() {return custId;}

    public int getBookId() {
        return bookId;
    }

    public void setCustId(int custId) {this.custId = custId;}
    public void setBookId(int bookId) {this.bookId = bookId;}
}
