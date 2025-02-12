package com.aquaticplants.southernaquaticplantsfarm.dao.custom;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Employee;
import com.aquaticplants.southernaquaticplantsfarm.Entity.User;
import com.aquaticplants.southernaquaticplantsfarm.dao.CrudDAO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface EmployeeDAO extends CrudDAO<Employee> {
    ArrayList<Employee> getEmployeeName() throws SQLException, ClassNotFoundException;
    boolean updateUserID(User user) throws SQLException, ClassNotFoundException;
    boolean deleteUserID(String userID) throws SQLException, ClassNotFoundException;
}
