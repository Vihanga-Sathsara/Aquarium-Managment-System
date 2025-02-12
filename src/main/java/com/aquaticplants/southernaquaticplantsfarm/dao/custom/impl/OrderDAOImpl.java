package com.aquaticplants.southernaquaticplantsfarm.dao.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Order;
import com.aquaticplants.southernaquaticplantsfarm.Entity.OrderDetail;
import com.aquaticplants.southernaquaticplantsfarm.dao.SQLUtil;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.OrderDAO;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.OrderDetailDAO;
import com.aquaticplants.southernaquaticplantsfarm.db.DBConnection;
import com.aquaticplants.southernaquaticplantsfarm.dto.BillingFormDTO;
import com.aquaticplants.southernaquaticplantsfarm.util.CrudUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class OrderDAOImpl implements OrderDAO {

    OrderDetailDAO orderDetailDAO = new OrderDetailDAOImpl();
    @Override
    public ArrayList<Order> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT * FROM orders");

        ArrayList<Order> orders = new ArrayList<>();


        while (rst.next()) {
            Order order = new Order(
                    rst.getString("orderID"),
                    rst.getString("date"),
                    rst.getDouble("totalAmount"),
                    rst.getString("customerID"),
                    rst.getString("time")
            );

            orders.add(order);
        }
        return orders;
    }

    @Override
    public boolean save(Order order) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute( "INSERT INTO orders (orderID,date,totalAmount,customerID,time) VALUES (?,?,?,?,?)",
                   order.getOrderID(),
                   order.getOrderDate(),
                   order.getTotalBill(),
                   order.getCustomerID(),
                   order.getOrderTime()
            );

    }

    @Override
    public boolean update(Order Dto) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT orderID FROM orders ORDER BY orderID DESC LIMIT 1");
        if(rst.next()){
            return rst.getString(1);
        }
        return null;
    }


    @Override
    public Map<String, Integer> getOrdersGroupedByDate() throws SQLException, ClassNotFoundException {
        Map<String, Integer> orderData = new HashMap<>();
        ResultSet resultSet = SQLUtil.execute("SELECT customerID, COUNT(orderID) AS orderCount FROM orders GROUP BY customerID");


        while (resultSet.next()) {
            String customerID = resultSet.getString("customerID");
            int orderCount = resultSet.getInt("orderCount");
            orderData.put(customerID, orderCount);
        }

        return orderData;
    }
}
