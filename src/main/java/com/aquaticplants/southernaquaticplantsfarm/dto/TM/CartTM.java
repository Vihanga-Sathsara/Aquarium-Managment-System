package com.aquaticplants.southernaquaticplantsfarm.dto.TM;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class CartTM {
    private String productID;
    private String productName;
    private String productType;
    private int quantity;
    private double price;
    private double totalPrice;
    
}
