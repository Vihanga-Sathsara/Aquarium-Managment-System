package com.aquaticplants.southernaquaticplantsfarm.bo.custom;

import com.aquaticplants.southernaquaticplantsfarm.bo.SuperBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.UserDTO;
import java.sql.SQLException;
import java.util.ArrayList;

public interface UserBO extends SuperBO {
    String getNewUserID() throws SQLException,ClassNotFoundException;
    ArrayList<UserDTO> getAllUsers() throws SQLException,ClassNotFoundException;
    boolean updateUsers(UserDTO userDTO) throws SQLException,ClassNotFoundException;
    boolean deleteUser(String id) throws SQLException,ClassNotFoundException;
    boolean saveUser(UserDTO userDTO) throws SQLException,ClassNotFoundException;
    boolean updatePassword(UserDTO userDTO) throws SQLException, ClassNotFoundException;
    String checkLogin(String username, String password) throws SQLException, ClassNotFoundException;
    String checkUser(String username) throws SQLException, ClassNotFoundException;
}
