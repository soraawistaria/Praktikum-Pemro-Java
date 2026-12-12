package com.example.praktikum7.controller;

import com.example.praktikum7.model.Book;
import com.example.praktikum7.model.Customer;
import com.example.praktikum7.model.Sale;
import com.example.praktikum7.service.BookService;
import com.example.praktikum7.service.CustomerService;
import com.example.praktikum7.service.SaleService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;

import java.sql.Date;

public class SaleController {
    @FXML
    private TextField quantityField;
    @FXML
    private TextField totalPriceField;
    @FXML
    private DatePicker saleDateField;
    @FXML
    private ComboBox<Customer> customerComboBox;
    @FXML
    private ComboBox<Book> bookComboBox;



    @FXML
    private TableView<Sale> saleTable;
    @FXML
    private TableColumn<Sale, Integer> quantityColumn;
    @FXML
    private TableColumn<Sale, Double> totalPriceColumn;
    @FXML
    private TableColumn<Sale, String> saleDateColumn;
    @FXML
    private TableColumn<Sale, Integer> customerColumn;
    @FXML
    private TableColumn<Sale, Integer> bookColumn;

    private final SaleService saleService = new SaleService();
    private final BookService bookService = new BookService();
    private final CustomerService customerService = new CustomerService();


    @FXML
    public void initialize(){
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        totalPriceColumn.setCellValueFactory(new PropertyValueFactory<>("total_price"));
        saleDateColumn.setCellValueFactory(new PropertyValueFactory<>("sale_date"));
        customerColumn.setCellValueFactory(new PropertyValueFactory<>("customer_id"));
        bookColumn.setCellValueFactory(new PropertyValueFactory<>("book_id"));
        customerColumn.setCellFactory(col -> new TableCell<Sale, Integer>() {
            @Override
            protected void updateItem(Integer customerId, boolean empty) {
                super.updateItem(customerId, empty);
                if (empty || customerId == null) {
                    setText(null);
                } else {
                    setText(customerComboBox.getItems().stream()
                            .filter(b -> b.getCustId() == customerId)
                            .map(Customer::getName)
                            .findFirst()
                            .orElse("ID " + customerId));
                }
            }
        });
        bookColumn.setCellFactory(col -> new TableCell<Sale, Integer>() {
            @Override
            protected void updateItem(Integer bookId, boolean empty) {
                super.updateItem(bookId, empty);
                if (empty || bookId == null) {
                    setText(null);
                } else {
                    setText(bookComboBox.getItems().stream()
                            .filter(b -> b.getBookId() == bookId)
                            .map(Book::getTitle)
                            .findFirst()
                            .orElse("ID " + bookId));
                }
            }
        });

        loadComboBoxBook();
        loadComboBoxCustomer();
        loadSale();

        saleTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, selectedSale) -> {
            if (selectedSale != null) {
                quantityField.setText(String.valueOf(selectedSale.getQuantity()));
                totalPriceField.setText(String.valueOf(selectedSale.getTotal_price()));

                if (selectedSale.getDate() != null) {
                    saleDateField.setValue(selectedSale.getDate().toLocalDate());
                }

                customerComboBox.getItems().stream()
                        .filter(c -> c.getCustId() == selectedSale.getCustId())
                        .findFirst()
                        .ifPresent(customerComboBox::setValue);

                bookComboBox.getItems().stream()
                        .filter(b -> b.getBookId() == selectedSale.getBookId())
                        .findFirst()
                        .ifPresent(bookComboBox::setValue);
            }
        });

    }

    private void loadSale(){
        saleTable.setItems(saleService.findAllSales());
    }

    private void showAlert(String title, String message){
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    public void handleAddSale(){
        try {
            Book selectedBook = bookComboBox.getValue();
            if (selectedBook == null) {
                showAlert("Validation Error", "Select a book");
                return;
            }
            Customer selectedCustomer = customerComboBox.getValue();
            if (selectedCustomer == null) {
                showAlert("Validation Error", "Select a customer");
                return;
            }
            int bookId = selectedBook.getBookId();
            int customerId = selectedCustomer.getCustId();
            int  quantity = Integer.parseInt(quantityField.getText());
            Sale sale = new Sale(0, quantity ,
                    Double.parseDouble(totalPriceField.getText()),
                    Date.valueOf(saleDateField.getValue()),
                    customerId,
                    bookId);
            int newBookStock = selectedBook.getStock() - quantity;
            selectedBook.setStock(newBookStock);
            bookService.updateBook(selectedBook);
            saleService.addSale(sale);
            loadSale();
            clearFields();


        }catch (IllegalArgumentException e){
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    public void handleEditSale(){
        Sale selectedSale = saleTable.getSelectionModel().getSelectedItem();
        if(selectedSale == null){
            showAlert("Selection Error", "Please select a sale from the table to edit");
            return;
        }
        Book selectedBook = bookComboBox.getValue();
        if (selectedBook == null) {
            showAlert("Validation Error", "Select a book");
            return;
        }
        Customer selectedCustomer = customerComboBox.getValue();
        if (selectedCustomer == null) {
            showAlert("Validation Error", "Select a customer");
            return;
        }
        int bookId = selectedBook.getBookId();
        int customerId = selectedCustomer.getCustId();
        int quantity = Integer.parseInt(quantityField.getText());
        try {
            selectedSale.setQuantity(quantity);
            selectedSale.setTotal_price(Double.parseDouble(totalPriceField.getText()));
            selectedSale.setDate(Date.valueOf(saleDateField.getValue()));
            selectedSale.setCustId(customerId);
            selectedSale.setBookId(bookId);

            saleService.updateSale(selectedSale);
            loadSale();
            clearFields();
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }
    @FXML
    public void handleDeleteSale(){
        Sale selectedSale = saleTable.getSelectionModel().getSelectedItem();
        if (selectedSale == null) {
            showAlert("Selection Error", "Please select a sale from the table to delete");
            return;
        }
        saleService.deleteSale(selectedSale.getSaleId());
        loadSale();
        clearFields();
    }
    private void clearFields(){
        quantityField.clear();
        totalPriceField.clear();
        saleDateField.setValue(null);
        bookComboBox.getSelectionModel().clearSelection();
        customerComboBox.getSelectionModel().clearSelection();
        bookComboBox.setValue(null);
        customerComboBox.setValue(null);
        bookComboBox.setPromptText("Pilih buku");
        customerComboBox.setPromptText("Pilih pelanggan");
        saleTable.getSelectionModel().clearSelection();
    }

    public void refreshData() {
        loadSale();
        loadComboBoxBook();
        loadComboBoxCustomer();
        clearFields();
    }

    public void loadComboBoxBook(){
        bookComboBox.setItems(bookService.findAllBooks());
        bookComboBox.setConverter(new StringConverter<Book>() {
            @Override
            public String toString(Book book) {
                return book == null ? "" : book.getTitle();
            }

            @Override
            public Book fromString(String s) {
                return null;
            }
        });
    }

    public void loadComboBoxCustomer(){
        customerComboBox.setItems(customerService.findAllCustomers());
        customerComboBox.setConverter(new StringConverter<Customer>() {
            @Override
            public String toString(Customer customer) {
                return customer == null ? "" : customer.getName();
            }

            @Override
            public Customer fromString(String s) {
                return null;
            }
        });
    }
}
