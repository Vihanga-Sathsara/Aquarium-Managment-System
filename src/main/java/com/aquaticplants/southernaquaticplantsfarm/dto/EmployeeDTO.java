package com.aquaticplants.southernaquaticplantsfarm.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class EmployeeDTO {
    private String employeeId;
    private String employeeName;
    private String employeeAddress;
    private String employeeContact;
    private String employeeGmail;


    public EmployeeDTO(String emplyeeName, String employeeID,String employeeGmail) {
        this.employeeName = emplyeeName;
        this.employeeId = employeeID;
        this.employeeGmail = employeeGmail;
    }

}

