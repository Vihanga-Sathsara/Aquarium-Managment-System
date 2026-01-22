package com.aquaticplants.southernaquaticplantsfarm.dao.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.User;
import com.aquaticplants.southernaquaticplantsfarm.dao.QueryDAOImpl;
import com.aquaticplants.southernaquaticplantsfarm.dao.SQLUtil;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.UserDAO;
import com.aquaticplants.southernaquaticplantsfarm.db.DBConnection;
import com.aquaticplants.southernaquaticplantsfarm.dto.UserDTO;
import com.aquaticplants.southernaquaticplantsfarm.util.CrudUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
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
            return SQLUtil.execute("INSERT INTO user VALUES (?,?,?,?,?)",
                    user.getUserID(),
                    user.getUserName(),
                    user.getJobRole(),
                    user.getPassword(),
                    user.getGmail()
            );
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
               return SQLUtil.execute("DELETE FROM user WHERE userID=?",userID);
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
    private String jobRole = "";
    private String gmail = "";

    @Override
    public String checkLogin(String username, String password) throws ClassNotFoundException {

            try(ResultSet rst = SQLUtil.execute("SELECT userName,userPassword,jobRole FROM user WHERE userName = ? and userPassword = ?",username,password)) {
                if(rst.next()) {
                    String storedUserName = rst.getString("userName");
                    String storedUserPassword = rst.getString("userPassword");

                    if (storedUserName.equals(username) && storedUserPassword.equals(password)) {
                        jobRole = rst.getString("jobRole");
                    } else {
                        jobRole = "";
                    }
                }
            } catch (Exception e) {
               throw new ClassNotFoundException();
            }
        return jobRole;
    }

    @Override
    public String checkUser(String username) throws ClassNotFoundException {


      try(ResultSet rst = SQLUtil.execute("SELECT userName,userGmail FROM user WHERE userName = ?",username)){
          if(rst.next()){
                    String storedUserName = rst.getString("userName");

                    if(storedUserName.equals(username)){
                        gmail = rst.getString("userGmail");
                    } else {
                        gmail = "";
                    }
                }
          } catch (Exception e) {
                throw new ClassNotFoundException();
          }
        return gmail;
    }
}
