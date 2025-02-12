package com.aquaticplants.southernaquaticplantsfarm.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class UserDTO {
    private String userID;
    private String userName;
    private String jobRole;
    private String password;
    private String gmail;
    private String employeeID;
    private String newPassword;
    private String  accGmail;

    public UserDTO(String userID, String userName, String jobRole, String password, String gmail) {
        this.userID = userID;
        this.userName = userName;
        this.jobRole = jobRole;
        this.password = password;
        this.gmail = gmail;
    }


    public UserDTO(String newPassword, String usergmail) {
        this.newPassword = newPassword;
        this.accGmail = usergmail;
    }

    public UserDTO(String userID, String userName, String jobRole, String password, String gmail, String employeeID) {
        this.userID = userID;
        this.userName = userName;
        this.jobRole = jobRole;
        this.password = password;
        this.gmail = gmail;
        this.employeeID = employeeID;
    }
}
