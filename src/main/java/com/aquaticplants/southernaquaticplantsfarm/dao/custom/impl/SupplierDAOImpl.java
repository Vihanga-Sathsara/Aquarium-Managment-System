package com.aquaticplants.southernaquaticplantsfarm.dao.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.dao.SQLUtil;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.SupplierDAO;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import com.aquaticplants.southernaquaticplantsfarm.Entity.Supplier;
import com.aquaticplants.southernaquaticplantsfarm.db.DBConnection;
import com.aquaticplants.southernaquaticplantsfarm.util.CrudUtil;


public class SupplierDAOImpl implements SupplierDAO {

    ProductsDetailDAOImpl productsDetailDAOImpl = new ProductsDetailDAOImpl();

    @Override
    public ArrayList<Supplier> getAll() throws SQLException, ClassNotFoundException {

        ResultSet rst = SQLUtil.execute("SELECT supplierID, supplierName, supplierAddress, supplierContact FROM supplier");

        ArrayList<Supplier> suppliers = new ArrayList<>();

        while (rst.next()) {
            Supplier supplier = new Supplier(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3),
                    rst.getString(4)
            );
            suppliers.add(supplier);
        }
        return suppliers;
    }

    @Override
    public boolean save(Supplier supplier) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("INSERT INTO supplier (supplierID, supplierName, supplierAddress, supplierContact) VALUES (?,?,?,?)",
                supplier.getId(),
                supplier.getName(),
                supplier.getAddress(),
                supplier.getContact()
        );
    }

    @Override
    public boolean delete(String supplierID) throws SQLException, ClassNotFoundException {

        Connection connection = null;

        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);
            boolean isProductDetailDelete = productsDetailDAOImpl.updateSupplierID(supplierID);

            if(isProductDetailDelete){
               boolean isDelete =   SQLUtil.execute("DELETE FROM supplier WHERE supplierID = ?",supplierID);
                if(isDelete){
                    connection.commit();
                    return true;
                }
            }
            connection.rollback();
            return false;
        }catch (Exception e) {
            connection.rollback();
            return false;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    @Override
    public boolean update(Supplier supplier) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute(
                "UPDATE supplier SET supplierName = ?, supplierAddress = ?, supplierContact = ? WHERE supplierID = ?",
                supplier.getName(),
                supplier.getAddress(),
                supplier.getContact(),
                supplier.getId()
        );
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT supplierID FROM supplier ORDER BY supplierID DESC LIMIT 1");

        if (rst.next()) {
            return rst.getString(1);
        }
        return null;
    }

}
