package com.aquaticplants.southernaquaticplantsfarm.dao.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.OrderDetail;
import com.aquaticplants.southernaquaticplantsfarm.dao.QueryDAOImpl;
import com.aquaticplants.southernaquaticplantsfarm.dao.SQLUtil;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.OrderDetailDAO;
import com.aquaticplants.southernaquaticplantsfarm.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class OrderDetailDAOImpl implements OrderDetailDAO {

    ProductFormDAOImpl productFormDAO = new ProductFormDAOImpl();
    QueryDAOImpl queryDAO = new QueryDAOImpl();
    @Override
    public ArrayList<OrderDetail> getAll() throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public boolean save(OrderDetail orderDetail) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute(
                "INSERT INTO ordersdetail VALUES (?,?,?,?)",
                orderDetail.getOrderID(),
                orderDetail.getProductID(),
                orderDetail.getQuantity(),
                orderDetail.getTotalPrice()
        );
    }


    @Override
    public boolean update(OrderDetail Dto) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        return "";
    }



    @Override
    public boolean saveOrderDetailsList(OrderDetail orderDetailsList) throws SQLException, ClassNotFoundException {

            boolean isOrderDetailsSaved = save(orderDetailsList);
            if(isOrderDetailsSaved) {
                System.out.println(orderDetailsList);
                boolean isProductUpdated = productFormDAO.reduceQty(orderDetailsList.getQuantity(), orderDetailsList.getProductID());
                if (!isProductUpdated) {
                    return false;

                }

            }

        return true;
    }



    @Override
    public ArrayList<OrderDetail> findProduct(String id) throws SQLException, ClassNotFoundException {
        return queryDAO.findProduct(id);
    }

    @Override
    public double calculateTotalIncome() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT SUM(totalPrice) AS total_income FROM ordersdetail");

        if (rst.next()) {
            return rst.getDouble("total_income"); // Retrieve the total income from the result set
        }
        return 0.0;
    }

    @Override
    public int countOrder() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT COUNT(*) AS total_orders FROM ordersdetail");

        if (rst.next()) {
            return rst.getInt("total_orders");
        }
        return 0;
    }


}
