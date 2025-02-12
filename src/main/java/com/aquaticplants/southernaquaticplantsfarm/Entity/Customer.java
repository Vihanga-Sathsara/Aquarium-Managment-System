package com.aquaticplants.southernaquaticplantsfarm.Entity;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Customer implements Serializable {
    private String Id;
    private String Name;
    private String Address;
    private String Contact;
    private String Gmail;

    public Customer(String customerName, String customerID) {
        this.Id = customerID;
        this.Name = customerName;
    }
}
