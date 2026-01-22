package com.aquaticplants.southernaquaticplantsfarm.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class OrderDetailsDTO {
    private String orderID;
    private String productID;
    private String productName;
    private int quantity;
    private double totalPrice;

    public OrderDetailsDTO(String orderID,String productID, int quantity, double totalPrice) {
        this.orderID = orderID;
        this.productID = productID;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }
}
