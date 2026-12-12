package com.example.praktikum7.dao.impl;

import com.example.praktikum7.config.DBConn;
import com.example.praktikum7.dao.BookDao;
import com.example.praktikum7.model.Book;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

public class BookDaoImpl implements BookDao {
    @Override
    public void addBook(Book book) {
        String query = "INSERT INTO books (title, author, price, stock) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(query))   {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setDouble(3, book.getPrice());
            ps.setInt(4, book.getStock());
            ps.executeUpdate();
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public ObservableList<Book> findAllBooks() {
        ObservableList<Book> list = FXCollections.observableArrayList();
        String query = "SELECT * FROM books";

        try (Connection con = DBConn.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                list.add(new Book(
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                ));
            }

        } catch (SQLException e){
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void updateBook(Book book) {
        String query = "UPDATE books SET title=?, author=?, price=?, stock=? WHERE book_id=?";

        try(Connection con = DBConn.getConnection();
            PreparedStatement ps = con.prepareStatement(query)){

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setDouble(3, book.getPrice());
            ps.setInt(4, book.getStock());
            ps.setInt(5, book.getBookId());
            ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }

    }

    @Override
    public void deleteBook(int bookId) {
        String query = "DELETE FROM books WHERE book_id=?";
        try(Connection con = DBConn.getConnection();
            PreparedStatement ps = con.prepareStatement(query)){
            ps.setInt(1, bookId);
            ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}