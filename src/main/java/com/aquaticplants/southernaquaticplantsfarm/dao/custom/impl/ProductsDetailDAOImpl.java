package com.aquaticplants.southernaquaticplantsfarm.dao.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Product;
import com.aquaticplants.southernaquaticplantsfarm.dao.SQLUtil;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.ProductsDetailDAO;
import com.aquaticplants.southernaquaticplantsfarm.db.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductsDetailDAOImpl implements ProductsDetailDAO {

    @Override
    public ArrayList<Product> getAll() throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public boolean save(Product product) throws SQLException, ClassNotFoundException {
       return SQLUtil.execute("INSERT INTO  productsdetail VALUES (?, ?)",
                product.getProductID(),
                product.getSupplier()
        );
    }

    @Override
    public boolean update(Product product) throws SQLException, ClassNotFoundException {
       return SQLUtil.execute("UPDATE productsdetail set supplierID = ? WHERE productID = ?",
                product.getSupplier(),
                product.getProductID()
        );
    }

    @Override
    public boolean delete(String productID) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("DELETE FROM productsdetail WHERE productID = ?",productID);
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        return "";
    }

    @Override
    public boolean updateSupplierID(String supplierID) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("UPDATE productsdetail SET supplierID = NULL WHERE supplierID = ?",supplierID);
    }

}
