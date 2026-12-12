package com.example.praktikum7.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Tab;

public class MainController {
    @FXML private CustomerController customerTabController;
    @FXML private BookController bookTabController;
    @FXML private SaleController saleTabController;

    @FXML
    private Tab saleTabContainer;
    @FXML private Tab bookTabContainer;
    @FXML private Tab customerTabContainer;


    @FXML
    public void initialize() {
        saleTabContainer.setOnSelectionChanged(event -> {
            if (saleTabContainer.isSelected() && saleTabContainer != null) {
                saleTabController.refreshData();
            }
        });
        bookTabContainer.setOnSelectionChanged(event -> {
            if (bookTabContainer.isSelected() && bookTabContainer != null) {
                bookTabController.refreshData();
            }
        });
        customerTabContainer.setOnSelectionChanged(event -> {
            if (customerTabContainer.isSelected() && customerTabContainer != null) {
                customerTabController.refreshData();
            }
        });
    }
}
