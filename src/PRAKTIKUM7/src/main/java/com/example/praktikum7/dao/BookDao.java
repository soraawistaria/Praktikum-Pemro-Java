package com.example.praktikum7.dao;

import com.example.praktikum7.model.Book;
import javafx.collections.ObservableList;

public interface BookDao {
    void addBook(Book book);
    ObservableList<Book> findAllBooks();
    void updateBook(Book book);
    void deleteBook(int bookId);
}
