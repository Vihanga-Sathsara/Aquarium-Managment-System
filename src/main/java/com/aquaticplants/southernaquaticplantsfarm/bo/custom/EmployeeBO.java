package com.aquaticplants.southernaquaticplantsfarm.bo.custom;

import com.aquaticplants.southernaquaticplantsfarm.bo.SuperBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.EmployeeDTO;

import java.sql.SQLException;
import java.util.ArrayList;


public interface EmployeeBO extends SuperBO {

    ArrayList<EmployeeDTO> getAllEmployees() throws SQLException, ClassNotFoundException;
    boolean saveEmployees(EmployeeDTO employeeDTO) throws SQLException, ClassNotFoundException;
    boolean deleteEmployees(String employeeID) throws SQLException, ClassNotFoundException;
    boolean updateEmployees(EmployeeDTO employeeDTO) throws SQLException, ClassNotFoundException;
    String getNextEmployeeID() throws SQLException, ClassNotFoundException;
    ArrayList<EmployeeDTO> getEmployeeName() throws SQLException, ClassNotFoundException;

}
