package com.aquaticplants.southernaquaticplantsfarm.dao.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.User;
import com.aquaticplants.southernaquaticplantsfarm.dao.QueryDAOImpl;
import com.aquaticplants.southernaquaticplantsfarm.dao.SQLUtil;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.UserDAO;
import com.aquaticplants.southernaquaticplantsfarm.db.DBConnection;
import com.aquaticplants.southernaquaticplantsfarm.dto.UserDTO;
import com.aquaticplants.southernaquaticplantsfarm.util.CrudUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UserDAOImpl implements UserDAO {
    QueryDAOImpl queryDAOImpl = new QueryDAOImpl();
    EmployeeDAOImpl employeeDAOImpl = new EmployeeDAOImpl();
    @Override
    public ArrayList<User> getAll() throws SQLException, ClassNotFoundException {
      return queryDAOImpl.getAllUserData();
    }

    @Override
    public boolean save(User user) throws SQLException, ClassNotFoundException {
        Connection connection = null;
        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);

            boolean isUserSaved = SQLUtil.execute("INSERT INTO user VALUES (?,?,?,?,?)",
                    user.getUserID(),
                    user.getUserName(),
                    user.getJobRole(),
                    user.getPassword(),
                    user.getGmail()
            );

            if (isUserSaved) {
                boolean isEmployeeDetailUpdate = employeeDAOImpl.updateUserID(user);
                if (isEmployeeDetailUpdate) {
                    connection.commit();
                    return true;
                }
            }
            connection.rollback();
            return false;
        } catch (Exception e) {
            connection.rollback();
            return false;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    @Override
    public boolean update(User user) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute(
                "UPDATE user SET userID = ?, userName = ?, jobRole = ?, userPassword = ?, userGmail = ? WHERE userID = ?",
                user.getUserID(),
                user.getUserName(),
                user.getJobRole(),
                user.getPassword(),
                user.getGmail(),
                user.getUserID()
        );
    }

    @Override
    public boolean delete(String userID) throws SQLException, ClassNotFoundException {

        Connection connection = null;

        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);
            boolean isUpdateEmployee = employeeDAOImpl.deleteUserID(userID);

            if(isUpdateEmployee){
                boolean isDelete = SQLUtil.execute("DELETE FROM user WHERE userID=?",userID);
                if(isDelete){
                    connection.commit();
                    return true;
                }
            }
            connection.rollback();
            return false;
        }catch (Exception e) {
            connection.rollback();
            return false;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT userID FROM user ORDER BY userID DESC LIMIT 1");
        if (rst.next()) {
            return rst.getString(1);
        }
        return null;
    }

    @Override
    public boolean updatePassword(User user) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute(
                "UPDATE user SET userPassword = ? WHERE userGmail = ?",
                user.getNewPassword(),
                user.getAccGmail()
        );
    }
}
