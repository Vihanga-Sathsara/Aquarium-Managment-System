package com.aquaticplants.southernaquaticplantsfarm.dao.custom;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Customer;
import com.aquaticplants.southernaquaticplantsfarm.dao.CrudDAO;
import java.sql.SQLException;
import java.util.ArrayList;

public interface CustomerDAO extends CrudDAO<Customer> {
    ArrayList<Customer> getCustomerName() throws SQLException, ClassNotFoundException;
}
