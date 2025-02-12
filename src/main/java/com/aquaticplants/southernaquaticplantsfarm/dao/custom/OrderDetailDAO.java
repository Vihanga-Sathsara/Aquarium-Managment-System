package com.aquaticplants.southernaquaticplantsfarm.dao.custom;

import com.aquaticplants.southernaquaticplantsfarm.Entity.OrderDetail;
import com.aquaticplants.southernaquaticplantsfarm.dao.CrudDAO;


import java.sql.SQLException;
import java.util.ArrayList;

public interface OrderDetailDAO extends CrudDAO<OrderDetail> {
    boolean saveOrderDetailsList(OrderDetail orderDetailsList) throws SQLException, ClassNotFoundException;

    ArrayList<OrderDetail> findProduct(String id) throws SQLException, ClassNotFoundException;
    double calculateTotalIncome() throws SQLException, ClassNotFoundException;
    int countOrder() throws SQLException, ClassNotFoundException;
}
