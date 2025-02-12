package com.aquaticplants.southernaquaticplantsfarm.dao.custom;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Order;
import com.aquaticplants.southernaquaticplantsfarm.Entity.OrderDetail;
import com.aquaticplants.southernaquaticplantsfarm.dao.CrudDAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;

public interface OrderDAO extends CrudDAO<Order> {
    Map<String, Integer> getOrdersGroupedByDate() throws SQLException, ClassNotFoundException;
}
