package com.aquaticplants.southernaquaticplantsfarm.dto.TM;


import com.aquaticplants.southernaquaticplantsfarm.dto.OrderDetailsDTO;
import lombok.*;

import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class CartTM {
    private String productID;
    private String productName;
    private String productType;
    private double price;
    private int quantity;
    private double totalPrice;



    public CartTM(String selectedItemId, String itemName, String prType, int cartQty, double unitPrice, double total) {
        this.productID = selectedItemId;
        this.productName = itemName;
        this.productType = prType;
        this.quantity = cartQty;
        this.price = unitPrice;
        this.totalPrice = total;
    }

}
