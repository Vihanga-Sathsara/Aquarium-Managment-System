package com.aquaticplants.southernaquaticplantsfarm.dao.custom;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Order;
import com.aquaticplants.southernaquaticplantsfarm.Entity.Product;
import com.aquaticplants.southernaquaticplantsfarm.dao.CrudDAO;
import com.aquaticplants.southernaquaticplantsfarm.dto.OrderDetailsDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface ProductFormDAO extends CrudDAO<Product>{
    ArrayList<Product> checkQuantity() throws SQLException,ClassNotFoundException;
    boolean reduceQty(int Quantity,String productID) throws SQLException, ClassNotFoundException;
}
