package com.aquaticplants.southernaquaticplantsfarm.dto;

import lombok.*;

import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class BillingFormDTO {
    private String orderID;
    private Date orderDate;
    private Double totalBill;
    private String customerID;
    private Time orderTime;

    private ArrayList<OrderDetailsDTO> orderDetailsDTOS;


    public BillingFormDTO(String orderID, String date, Double totalBill, String customerID, String time) {
        this.orderID = orderID;
        this.orderDate = Date.valueOf(date);
        this.totalBill = totalBill;
        this.customerID = customerID;
        this.orderTime = Time.valueOf(time);
    }


    public BillingFormDTO(String orderID, Date orderDate, Double totalBill, String customerID, Time orderTime) {
        this.orderID = orderID;
        this.orderDate = orderDate;
        this.totalBill = totalBill;
        this.customerID = customerID;
        this.orderTime = orderTime;
    }
}
