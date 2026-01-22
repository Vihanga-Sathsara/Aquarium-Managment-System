package com.aquaticplants.southernaquaticplantsfarm.Entity;

import lombok.*;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Time;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Appointment implements Serializable {
        private String appointmentID;
        private String customerID;
        private Date date;
        private Time time;
        private String employeeID;
        private Double price;
        private String requirement;
}
