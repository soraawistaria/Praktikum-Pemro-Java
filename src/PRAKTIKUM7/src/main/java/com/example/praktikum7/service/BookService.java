package com.example.praktikum7.service;

import com.example.praktikum7.dao.BookDao;
import com.example.praktikum7.dao.impl.BookDaoImpl;
import com.example.praktikum7.model.Book;
import javafx.collections.ObservableList;

public class BookService {
    public final BookDao bookDao = new BookDaoImpl();

    public void addBook(Book book) {
        validateBook(book);
        bookDao.addBook(book);
    }

    public ObservableList<Book> findAllBooks() {
        return bookDao.findAllBooks();
    }
    public void updateBook(Book book) {
        validateBook(book);
        bookDao.updateBook(book);
    }
    public void deleteBook(int bookId) {
        bookDao.deleteBook(bookId);
    }

    private void validateBook(Book book) {
        if(book.getTitle() == null || book.getTitle().isBlank() || book.getAuthor() == null || book.getAuthor().isBlank() || book.getPrice() <= 0 || book.getStock() <= 0
        ) {
            throw new IllegalArgumentException("All books fields must be filled");
        }
    }
}
