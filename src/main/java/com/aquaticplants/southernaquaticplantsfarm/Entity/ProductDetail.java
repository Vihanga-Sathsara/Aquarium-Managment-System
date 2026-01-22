package com.aquaticplants.southernaquaticplantsfarm.Entity;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ProductDetail implements Serializable {
    private String productID;
    private String productName;
    private String productType;
    private int quantity;
    private double buyPrice;
    private double sellPrice;
    private String supplier;
}
