package com.aquaticplants.southernaquaticplantsfarm.bo.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Employee;
import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.EmployeeBO;
import com.aquaticplants.southernaquaticplantsfarm.dao.DAOFactory;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.EmployeeDAO;
import com.aquaticplants.southernaquaticplantsfarm.dto.EmployeeDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public class EmployeeBOImpl implements EmployeeBO {

    EmployeeDAO employeeDAO = (EmployeeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOType.EMPLOYEE);
    @Override
    public ArrayList<EmployeeDTO> getAllEmployees() throws SQLException, ClassNotFoundException {
        ArrayList<Employee> employees = employeeDAO.getAll();
        ArrayList<EmployeeDTO> employeeDTOs = new ArrayList<>();

        for (Employee employee : employees) {
            EmployeeDTO employeeDTO = new EmployeeDTO();
            employeeDTO.setEmployeeId(employee.getEmployeeId());
            employeeDTO.setEmployeeName(employee.getEmployeeName());
            employeeDTO.setEmployeeAddress(employee.getEmployeeAddress());
            employeeDTO.setEmployeeContact(employee.getEmployeeContact());
            employeeDTO.setEmployeeGmail(employee.getEmployeeGmail());
            employeeDTOs.add(employeeDTO);
        }
        return employeeDTOs;
    }

    @Override
    public boolean saveEmployees(EmployeeDTO employeeDTO) throws SQLException, ClassNotFoundException {
        Employee employee = new Employee(employeeDTO.getEmployeeId(),employeeDTO.getEmployeeName(),employeeDTO.getEmployeeAddress(),employeeDTO.getEmployeeContact(),employeeDTO.getEmployeeGmail());
        return employeeDAO.save(employee);
    }

    @Override
    public boolean deleteEmployees(String employeeID) throws SQLException, ClassNotFoundException {
        return employeeDAO.delete(employeeID);
    }

    @Override
    public boolean updateEmployees(EmployeeDTO employeeDTO) throws SQLException, ClassNotFoundException {
        Employee employee = new Employee(employeeDTO.getEmployeeId(),employeeDTO.getEmployeeName(),employeeDTO.getEmployeeAddress(),employeeDTO.getEmployeeContact(),employeeDTO.getEmployeeGmail());
        return employeeDAO.update(employee);
    }

    @Override
    public String getNextEmployeeID() throws SQLException, ClassNotFoundException {
        return employeeDAO.generateNewId();
    }

    @Override
    public ArrayList<EmployeeDTO> getEmployeeName() throws SQLException, ClassNotFoundException {
       ArrayList<Employee> employees = employeeDAO.getEmployeeName();
       ArrayList<EmployeeDTO> employeeDTOs = new ArrayList<>();

       for (Employee employee : employees) {
           EmployeeDTO employeeDTO = new EmployeeDTO();
           employeeDTO.setEmployeeId(employee.getEmployeeId());
           employeeDTO.setEmployeeName(employee.getEmployeeName());
           employeeDTO.setEmployeeGmail(employee.getEmployeeGmail());
           employeeDTOs.add(employeeDTO);
       }
       return employeeDTOs;
    }
}
