package com.aquaticplants.southernaquaticplantsfarm.dao.custom;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Product;
import com.aquaticplants.southernaquaticplantsfarm.dao.CrudDAO;

import java.sql.SQLException;

public interface ProductsDetailDAO extends CrudDAO<Product> {
    boolean updateSupplierID(String supplierID) throws SQLException,ClassNotFoundException;
}
