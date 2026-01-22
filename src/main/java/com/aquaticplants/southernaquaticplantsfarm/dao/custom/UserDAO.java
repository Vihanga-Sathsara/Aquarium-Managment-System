package com.aquaticplants.southernaquaticplantsfarm.dao.custom;

import com.aquaticplants.southernaquaticplantsfarm.Entity.User;
import com.aquaticplants.southernaquaticplantsfarm.dao.CrudDAO;
import java.sql.SQLException;

public interface UserDAO extends CrudDAO<User> {
    boolean updatePassword(User user) throws SQLException, ClassNotFoundException;
    String checkLogin(String username, String password) throws SQLException, ClassNotFoundException;
    String checkUser(String username) throws SQLException, ClassNotFoundException;
}
