package com.aquaticplants.southernaquaticplantsfarm.dto;

import javafx.collections.ObservableList;
import lombok.*;

import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class ProductsFormDTO {
    private String productID;
    private String productName;
    private String productType;
    private int quantity;
    private double buyPrice;
    private double sellPrice;
    private String supplier;


    public ProductsFormDTO(String productID, String productName, String productType,int quantity,double sellPrice) {
        this.productID = productID;
        this.productName = productName;
        this.productType = productType;
        this.quantity = quantity;
        this.sellPrice = sellPrice;
    }

    public ProductsFormDTO(String productID, String productName, int productQuantity) {
            this.productID = productID;
            this.productName = productName;
            this.quantity = productQuantity;
    }

    public ProductsFormDTO(String productID, String productName, String productType, int productQuantity, double buyPrice, double sellPrice) {
        this.productID = productID;
        this.productName = productName;
        this.productType = productType;
        this.quantity = productQuantity;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
    }
}
