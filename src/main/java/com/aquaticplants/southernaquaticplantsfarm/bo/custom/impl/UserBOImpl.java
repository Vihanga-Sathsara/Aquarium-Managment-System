package com.aquaticplants.southernaquaticplantsfarm.bo.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.User;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.UserBO;
import com.aquaticplants.southernaquaticplantsfarm.dao.DAOFactory;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.EmployeeDAO;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.UserDAO;
import com.aquaticplants.southernaquaticplantsfarm.db.DBConnection;
import com.aquaticplants.southernaquaticplantsfarm.dto.UserDTO;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class UserBOImpl implements UserBO {
   private final UserDAO userDAO = (UserDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOType.USER);
   private final EmployeeDAO employeeDAO = (EmployeeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOType.EMPLOYEE);
    @Override
    public String getNewUserID() throws SQLException, ClassNotFoundException {
        return userDAO.generateNewId();
    }

    @Override
    public ArrayList<UserDTO> getAllUsers() throws SQLException, ClassNotFoundException {
       ArrayList<User> users = userDAO.getAll();
       ArrayList<UserDTO> userDTO = new ArrayList<>();

       for (User user : users) {
           userDTO.add(new UserDTO(
                   user.getUserID(),
                   user.getUserName(),
                   user.getJobRole(),
                   user.getPassword(),
                   user.getGmail(),
                   user.getEmployeeID()

           ));
       }
       return userDTO;
    }

    @Override
    public boolean updateUsers(UserDTO userDTO) throws SQLException, ClassNotFoundException {
      User user = new User(userDTO.getUserID(),userDTO.getUserName(),userDTO.getJobRole(),userDTO.getPassword(),userDTO.getGmail());
      return userDAO.update(user);
    }

    @Override
    public boolean deleteUser(String userID) throws SQLException {
        Connection connection = null;

        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);
            boolean isUpdateEmployee = employeeDAO.deleteUserID(userID);

            if(isUpdateEmployee){
                boolean isDelete = userDAO.delete(userID);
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
    public boolean saveUser(UserDTO userDTO) throws SQLException {
        User user = new User(userDTO.getUserID(),userDTO.getUserName(),userDTO.getJobRole(),userDTO.getPassword(),userDTO.getGmail(),userDTO.getEmployeeID());
        Connection connection = null;
        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);

            boolean isUserSaved = userDAO.save(user);

            if (isUserSaved) {
                boolean isEmployeeDetailUpdate = employeeDAO.updateUserID(user);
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
    public boolean updatePassword(UserDTO userDTO) throws SQLException, ClassNotFoundException {
        User user = new User(userDTO.getNewPassword(),userDTO.getAccGmail());
        return userDAO.update(user);
    }

    @Override
    public String checkLogin(String username, String password) throws SQLException, ClassNotFoundException {
        return userDAO.checkLogin(username,password);
    }

    @Override
    public String checkUser(String username) throws SQLException, ClassNotFoundException {
        return userDAO.checkUser(username);
    }
}
