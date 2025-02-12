package com.aquaticplants.southernaquaticplantsfarm.Entity;

import java.io.Serializable;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Product implements Serializable {

    private String productID;
    private String productName;
    private String productType;
    private int quantity;
    private double buyPrice;
    private double sellPrice;
    private String supplier;


    public Product(String productID, String productName, int quantity){
        this.productID = productID;
        this.productName = productName;
        this.quantity = quantity;
    }

}
