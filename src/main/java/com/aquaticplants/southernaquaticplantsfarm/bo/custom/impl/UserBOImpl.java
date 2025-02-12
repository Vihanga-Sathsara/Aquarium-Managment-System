package com.aquaticplants.southernaquaticplantsfarm.bo.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.User;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.UserBO;
import com.aquaticplants.southernaquaticplantsfarm.dao.DAOFactory;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.UserDAO;
import com.aquaticplants.southernaquaticplantsfarm.dto.UserDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public class UserBOImpl implements UserBO {
   private final UserDAO userDAO = (UserDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOType.USER);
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
    public boolean deleteUser(String userID) throws SQLException, ClassNotFoundException {
        return userDAO.delete(userID);
    }

    @Override
    public boolean saveUser(UserDTO userDTO) throws SQLException, ClassNotFoundException {
        User user = new User(userDTO.getUserID(),userDTO.getUserName(),userDTO.getJobRole(),userDTO.getPassword(),userDTO.getGmail(),userDTO.getEmployeeID());
        return userDAO.save(user);
    }

    @Override
    public boolean updatePassword(UserDTO userDTO) throws SQLException, ClassNotFoundException {
        User user = new User(userDTO.getNewPassword(),userDTO.getAccGmail());
        return userDAO.update(user);
    }
}
