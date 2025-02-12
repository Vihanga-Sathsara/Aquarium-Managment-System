package com.aquaticplants.southernaquaticplantsfarm.dao;

import com.aquaticplants.southernaquaticplantsfarm.Entity.OrderDetail;
import com.aquaticplants.southernaquaticplantsfarm.Entity.Product;
import com.aquaticplants.southernaquaticplantsfarm.Entity.User;
import com.aquaticplants.southernaquaticplantsfarm.dto.OrderDetailsDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface QueryDAO extends SuperDAO{

    ArrayList<Product> getAllData() throws SQLException,ClassNotFoundException;
    ArrayList<User> getAllUserData() throws SQLException,ClassNotFoundException;
    ArrayList<OrderDetail> findProduct(String id) throws SQLException, ClassNotFoundException;

}
