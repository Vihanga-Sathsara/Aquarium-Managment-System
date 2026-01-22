package com.aquaticplants.southernaquaticplantsfarm.Entity;

import lombok.*;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Order implements Serializable {
    private String orderID;
    private Date orderDate;
    private Double totalBill;
    private String customerID;
    private Time orderTime;

    private ArrayList<OrderDetail> orderDetails;

    public Order(String orderID, String date, Double totalBill, String customerID, String time) {
        this.orderID = orderID;
        this.orderDate = Date.valueOf(date);
        this.totalBill = totalBill;
        this.customerID = customerID;
        this.orderTime = Time.valueOf(time);
    }

    public Order(String orderID, Date orderDate, Double totalBill, String customerID, Time orderTime) {
        this.orderID = orderID;
        this.orderDate = orderDate;
        this.totalBill = totalBill;
        this.customerID = customerID;
        this.orderTime = orderTime;
    }
}
