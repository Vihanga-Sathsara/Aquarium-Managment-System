package com.aquaticplants.southernaquaticplantsfarm.Model;

import com.aquaticplants.southernaquaticplantsfarm.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginFormModel {

    private String jobRole = "";
    private String gmail = "";


    public String checkLogin(String username, String password) throws SQLException, ClassNotFoundException {

        String sql = "SELECT userName,userPassword,jobRole FROM user WHERE userName = ? and userPassword = ?";
        Connection conn = DBConnection.getInstance().getConnection();

        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, username);
            ps.setString(2, password);

            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    String storedUserName = rs.getString("userName");
                    String storedUserPassword = rs.getString("userPassword");

                    if(storedUserName.equals(username) && storedUserPassword.equals(password)){
                        jobRole = rs.getString("jobRole");
                    } else {
                        jobRole = "";
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return jobRole;

    }

    public String checkUser(String username) throws SQLException, ClassNotFoundException {

        String sql = "SELECT userName,userGmail FROM user WHERE userName = ?";
        Connection conn = DBConnection.getInstance().getConnection();

        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, username);

            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    String storedUserName = rs.getString("userName");

                    if(storedUserName.equals(username)){
                       gmail = rs.getString("userGmail");
                    } else {
                       gmail = "";
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return gmail;
    }

}
