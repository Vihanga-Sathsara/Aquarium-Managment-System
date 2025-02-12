package com.aquaticplants.southernaquaticplantsfarm.Entity;


import com.aquaticplants.southernaquaticplantsfarm.dto.OrderDetailsDTO;
import lombok.*;

import java.util.ArrayList;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderDetail {
    private String orderID;
    private String productID;
    private String productName;
    private int quantity;
    private double totalPrice;


    public OrderDetail(String productID,String productName, int quantity, double totalPrice) {
        this.productID = productID;
        this.productName = productName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }


}
