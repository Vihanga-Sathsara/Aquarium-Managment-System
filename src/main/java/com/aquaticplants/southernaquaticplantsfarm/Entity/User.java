package com.aquaticplants.southernaquaticplantsfarm.Entity;

import lombok.*;

import java.io.Serializable;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User implements Serializable {
    private String userID;
    private String userName;
    private String jobRole;
    private String password;
    private String gmail;
    private String employeeID;
    private String newPassword;
    private String  accGmail;

    public User(String userID, String userName, String jobRole, String password, String gmail) {
        this.userID = userID;
        this.userName = userName;
        this.jobRole = jobRole;
        this.password = password;
        this.gmail = gmail;
    }


    public User(String newPassword, String usergmail) {
        this.newPassword = newPassword;
        this.accGmail = usergmail;
    }

    public User(String userID, String userName, String jobRole, String password, String gmail, String employeeID) {
        this.userID = userID;
        this.userName = userName;
        this.jobRole = jobRole;
        this.password = password;
        this.gmail = gmail;
        this.employeeID = employeeID;
    }
}
