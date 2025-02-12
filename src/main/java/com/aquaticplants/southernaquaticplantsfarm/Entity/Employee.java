package com.aquaticplants.southernaquaticplantsfarm.Entity;

import lombok.*;
import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Employee implements Serializable {
    private String employeeId;
    private String employeeName;
    private String employeeAddress;
    private String employeeContact;
    private String employeeGmail;

    public Employee(String employeeID, String emplyeeName, String employeeGmail) {
        this.employeeId = employeeID;
        this.employeeName = emplyeeName;
        this.employeeGmail = employeeGmail;
    }
}
