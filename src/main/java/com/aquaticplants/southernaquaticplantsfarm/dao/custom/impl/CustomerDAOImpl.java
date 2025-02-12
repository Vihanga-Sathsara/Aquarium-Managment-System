package com.aquaticplants.southernaquaticplantsfarm.dao.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Customer;
import com.aquaticplants.southernaquaticplantsfarm.dao.SQLUtil;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.CustomerDAO;
import com.aquaticplants.southernaquaticplantsfarm.util.CrudUtil;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerDAOImpl implements CustomerDAO {

    @Override
    public ArrayList<Customer> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT customerID, customerName, customerAddress, customerContact,customerGmail FROM customer");
        ArrayList<Customer> customers = new ArrayList<>();

        while (rst.next()) {
            Customer customer = new Customer(
                    rst.getString("customerID"),
                    rst.getString("customerName"),
                    rst.getString("customerAddress"),
                    rst.getString("customerContact"),
                    rst.getString("customerGmail")
            );
            customers.add(customer);
        }

        return customers;
    }

    @Override
    public boolean save(Customer customer) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("INSERT INTO customer (customerID, customerName, customerAddress, customerContact,customerGmail) VALUES (?,?,?,?,?)",

                customer.getId(),
                customer.getName(),
                customer.getAddress(),
                customer.getContact(),
                customer.getGmail()
        );
    }

    @Override
    public boolean update(Customer customer) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute(
                "UPDATE customer SET customerName = ?, customerAddress = ?, customerContact = ?,customerGmail = ? WHERE customerID = ?",
                customer.getName(),
                customer.getAddress(),
                customer.getContact(),
                customer.getGmail(),
                customer.getId()
        );
    }

    @Override
    public boolean delete(String customerID) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM customer WHERE customerID=?",customerID);
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT customerID FROM customer ORDER BY customerID DESC LIMIT 1");
        if (rst.next()) {
            return rst.getString(1);
        }
        return "CU001";
    }

    @Override
    public ArrayList<Customer> getCustomerName() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT customerID,customerName FROM customer");

        ArrayList<Customer> customers = new ArrayList<>();

        while (rst.next()) {
            Customer customer = new Customer(
                    rst.getString("customerName"),
                    rst.getString("customerID")
            );
            customers.add(customer);
        }
        return customers;
    }
}
