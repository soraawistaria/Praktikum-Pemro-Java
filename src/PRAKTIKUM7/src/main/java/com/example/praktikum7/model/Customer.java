package com.example.praktikum7.model;

public class Customer {
    private int custId;
    private String name;
    private String email;
    private String telp;

    Customer(int custId, String name, String email, String telp) {
        this.custId = custId;
        this.name = name;
        this.email = email;
        this.telp = telp;
    }

    public int getCustId() {
        return custId;
    }

    public void setCustId(int custId) {
        this.custId = custId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelp() {
        return telp;
    }

    public void setTelp(String telp) {
        this.telp = telp;
    }
}
