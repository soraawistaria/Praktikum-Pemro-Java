package com.example.praktikum7.controller;

import com.example.praktikum7.model.Customer;
import com.example.praktikum7.service.CustomerService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class CustomerController {
    @FXML
    private TextField nameField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField phoneField;

    @FXML
    private TableView<Customer> customerTable;
    @FXML
    private TableColumn<Customer, Integer> nameColumn;
    @FXML
    private TableColumn<Customer, Integer> emailColumn;
    @FXML
    private TableColumn<Customer, Integer> phoneColumn;

    private final CustomerService customerService = new CustomerService();

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));

        loadCustomer();

        customerTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, selectedCustomer) -> {
                    if (selectedCustomer != null) {
                        nameField.setText(selectedCustomer.getName());
                        emailField.setText(selectedCustomer.getEmail());
                        phoneField.setText(selectedCustomer.getPhone());
                    }
                }
        );
    }

    private void loadCustomer(){
        customerTable.setItems(customerService.findAllCustomers());
    }

    private void clearFields(){
        nameField.clear();
        emailField.clear();
        phoneField.clear();
        customerTable.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message){
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleAddCustomer(){
        try {
            Customer customer = new Customer(0, nameField.getText(), emailField.getText(), phoneField.getText());
            customerService.addCustomer(customer);
            loadCustomer();
            clearFields();
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    private void handleDeleteCustomer(){
        Customer selectedCustomer = customerTable.getSelectionModel().getSelectedItem();
        if (selectedCustomer == null) {
            showAlert("Selection Error", "Please select a customer from the table to delete");
            return;
        }

        customerService.deleteCustomer(selectedCustomer.getCustId());
        loadCustomer();
        clearFields();
    }

    @FXML
    private void handleEditCustomer(){
        Customer selectedCustomer = customerTable.getSelectionModel().getSelectedItem();
        if (selectedCustomer == null) {
            showAlert("Selection Error", "Please select a customer from the table to edit");
            return;
        }

        try {
            selectedCustomer.setName(nameField.getText());
            selectedCustomer.setEmail(emailField.getText());
            selectedCustomer.setPhone(phoneField.getText());

            customerService.updateCustomer(selectedCustomer);
            loadCustomer();
            clearFields();
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }
    public  void refreshData(){
        loadCustomer();
        clearFields();
    }
}
