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

    public OrderDetailsDTO(String productID,String productName, int quantity, double totalPrice) {
        this.productID = productID;
        this.productName = productName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }
}
