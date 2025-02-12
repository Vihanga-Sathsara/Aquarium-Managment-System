package com.aquaticplants.southernaquaticplantsfarm.dao.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Employee;
import com.aquaticplants.southernaquaticplantsfarm.Entity.User;
import com.aquaticplants.southernaquaticplantsfarm.dao.SQLUtil;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.EmployeeDAO;
import com.aquaticplants.southernaquaticplantsfarm.dto.EmployeeDTO;
import com.aquaticplants.southernaquaticplantsfarm.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EmployeeDAOImpl implements EmployeeDAO {

    @Override
    public ArrayList<Employee> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT employeeID, emplyeeName, emplyeeAddress, emplyeeContact, employeeGmail FROM employee");

        ArrayList<Employee> employees = new ArrayList<>();

        while (rst.next()) {
            Employee employee = new Employee(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3),
                    rst.getString(4),
                    rst.getString(5)
            );
            employees.add(employee);
        }
        return employees;
    }

    @Override
    public boolean save(Employee employee) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("INSERT INTO employee (employeeID, emplyeeName, emplyeeAddress, emplyeeContact, employeeGmail) VALUES (?,?,?,?,?)",

                employee.getEmployeeId(),
                employee.getEmployeeName(),
                employee.getEmployeeAddress(),
                employee.getEmployeeContact(),
                employee.getEmployeeGmail()
        );
    }

    @Override
    public boolean update(Employee employee) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute(
                "UPDATE employee SET emplyeeName = ?, emplyeeAddress = ?, emplyeeContact = ?, employeeGmail = ? WHERE employeeID = ?",
                employee.getEmployeeName(),
                employee.getEmployeeAddress(),
                employee.getEmployeeContact(),
                employee.getEmployeeGmail(),
                employee.getEmployeeId()
        );
    }

    @Override
    public boolean delete(String EmployeeID) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("DELETE FROM employee WHERE employeeID=?",EmployeeID);
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT employeeID FROM employee ORDER BY employeeID DESC LIMIT 1");

        if (rst.next()) {
            return rst.getString(1);
        }
        return null;
    }

    @Override
    public ArrayList<Employee> getEmployeeName() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT employeeID,emplyeeName,employeeGmail FROM employee");
        ArrayList<Employee> employees = new ArrayList<>();

        while (rst.next()) {
            Employee employee = new Employee(
                    rst.getString("employeeID"),
                    rst.getString("emplyeeName"),
                    rst.getString("employeeGmail")
            );
            employees.add(employee);
        }
        return employees;
    }

    @Override
    public boolean updateUserID(User user) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("UPDATE employee SET userID = ?  WHERE employeeID = ?",
                user.getUserID(),
                user.getEmployeeID()
        );
    }

    public boolean deleteUserID(String userID) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("UPDATE employee SET userID = NULL WHERE userID = ?",userID);
    }

}
