package com.aquaticplants.southernaquaticplantsfarm.dto;

import lombok.*;

import java.sql.Date;
import java.sql.Time;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AppointmentDTO {
    private String appointmentID;
    private String customerID;
    private Date date;
    private Time time;
    private String employeeID;
    private Double price;
    private String requirement;
}
