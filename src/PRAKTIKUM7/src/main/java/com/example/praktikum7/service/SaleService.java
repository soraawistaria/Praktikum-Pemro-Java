package com.example.praktikum7.service;


import com.example.praktikum7.dao.SaleDao;
import com.example.praktikum7.dao.impl.SaleDaoImpl;
import com.example.praktikum7.model.Sale;
import javafx.collections.ObservableList;

public class SaleService {
    public final SaleDao saleDao = new SaleDaoImpl();

    public void addSale(Sale sale) {
        validateSale(sale);
        saleDao.addSale(sale);
    }

    public ObservableList<Sale> findAllSales() {
        return saleDao.findAllSales();
    }

    public void updateSale(Sale sale) {
        validateSale(sale);
        saleDao.updateSale(sale);
    }

    public void deleteSale(int salesId) {
        saleDao.deleteSale(salesId);
    }

    public void validateSale(Sale sale) {
        if (sale.getQuantity() <= 0 || sale.getTotal_price() <= 0 || sale.getDate() == null || sale.getCustId() <= 0 || sale.getBookId() <= 0) {
            throw new IllegalArgumentException("All Sale fields must be filled");
        }
    }
}
