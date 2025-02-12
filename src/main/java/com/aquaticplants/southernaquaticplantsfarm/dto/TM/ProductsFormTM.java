package com.aquaticplants.southernaquaticplantsfarm.dto.TM;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductsFormTM {
    private String productID;
    private String productName;
    private String productType;
    private int quantity;
    private double buyPrice;
    private double sellPrice;
    private String supplier;

    public ProductsFormTM(String productID, String productName, String productType, int quantity, double sellPrice) {
        this.productID = productID;
        this.productName = productName;
        this.productType = productType;
        this.quantity = quantity;
        this.sellPrice = sellPrice;
    }

    public ProductsFormTM(String productID, String productName, String productType, int quantity, double buyPrice, double sellPrice) {
        this.productID = productID;
        this.productName = productName;
        this.productType = productType;
        this.quantity = quantity;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
    }
}
