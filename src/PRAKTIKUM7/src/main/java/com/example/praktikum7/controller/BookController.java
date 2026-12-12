package com.example.praktikum7.controller;

import com.example.praktikum7.model.Book;
import com.example.praktikum7.service.BookService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class BookController {
    @FXML
    private TextField titleField;
    @FXML
    private TextField authorField;
    @FXML
    private TextField priceField;
    @FXML
    private TextField stockField;

    @FXML
    private TableView<Book> bookTable;
    @FXML
    private TableColumn<Book, Integer> titleColumn;
    @FXML
    private TableColumn<Book, Integer> authorColumn;
    @FXML
    private TableColumn<Book, Integer> priceColumn;
    @FXML
    private TableColumn<Book, Integer> stockColumn;


    private final BookService bookService = new BookService();

    @FXML
    public void initialize()
    {
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        stockColumn.setCellValueFactory(new PropertyValueFactory<>("stock"));

        loadBook();

        bookTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, selectedBook) -> {
            if(selectedBook != null){
                titleField.setText(selectedBook.getTitle());
                authorField.setText(selectedBook.getAuthor());
                priceField.setText(String.valueOf(selectedBook.getPrice()));
                stockField.setText(String.valueOf(selectedBook.getStock()));
            }
        });


    }

    private void loadBook(){
        bookTable.setItems(bookService.findAllBooks());
    }
    private void showAlert(String title, String message){
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearFields()
    {
        titleField.clear();
        authorField.clear();
        priceField.clear();
        stockField.clear();
    }

    @FXML
    private void handleAddBook()
    {
        try {
            Book book =  new Book(0, titleField.getText(), authorField.getText(), Double.parseDouble(priceField.getText()), Integer.parseInt(stockField.getText()));
            bookService.addBook(book);
            loadBook();
            clearFields();
        }catch (IllegalArgumentException e){
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    private void handleDeleteBook()
    {
        Book selectedBook = bookTable.getSelectionModel().getSelectedItem();
        if(selectedBook == null){
            showAlert("Selection Error", "Please select a book from the table to delete");
            return;
        }

        bookService.deleteBook(selectedBook.getBookId());
        loadBook();
        clearFields();

    }

    @FXML
    private void handleEditBook()
    {
        Book selectedBook = bookTable.getSelectionModel().getSelectedItem();
        if(selectedBook == null){
            showAlert("Selection Error", "Please select a book from the table to edit");
            return;
        }

        try {
            selectedBook.setTitle(titleField.getText());
            selectedBook.setAuthor(authorField.getText());
            selectedBook.setPrice(Double.parseDouble(priceField.getText()));
            selectedBook.setStock(Integer.parseInt(stockField.getText()));

            bookService.updateBook(selectedBook);
            loadBook();
            clearFields();
        }catch (IllegalArgumentException e){
            showAlert("Validation Error", e.getMessage());
        }
    }
    public void refreshData(){
        loadBook();
        clearFields();
    }
    public void updateStock(Book book){
        bookService.updateBook(book);
    }
}
