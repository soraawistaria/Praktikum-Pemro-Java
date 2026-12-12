package com.example.praktikum7.dao.impl;

import com.example.praktikum7.config.DBConn;
import com.example.praktikum7.model.Customer;

import java.sql.*;

import com.example.praktikum7.dao.CustomerDao;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class CustomerDaoImpl implements CustomerDao {
    @Override
    public void addCustomer(Customer customer){
        String query = "INSERT INTO customers (name, email, phone) VALUES (?, ?, ?)";
        try (Connection conn = DBConn.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setString(3, customer.getPhone());
            pstmt.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public ObservableList<Customer> findAllCustomers() {
        ObservableList<Customer> list = FXCollections.observableArrayList();
        String query = "SELECT * FROM customers";

        try (Connection conn = DBConn.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                list.add(new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone")
                ));

            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void updateCustomer(Customer customer) {
        String query = "UPDATE customers SET name = ?, email = ?, phone = ?, WHERE customer_id = ?";
        try (Connection conn = DBConn.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setString(3, customer.getPhone());
            pstmt.setInt(4, customer.getCustId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteCustomer(int custId) {
        String query = "DELETE FROM customers WHERE customer_id = ?";
        try (Connection conn = DBConn.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, custId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
