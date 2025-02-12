package com.aquaticplants.southernaquaticplantsfarm.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class CustomerDTO {

    private String Id;
    private String Name;
    private String Address;
    private String Contact;
    private String Gmail;

    public CustomerDTO(String customerName, String customerID) {
        this.Id = customerID;
        this.Name = customerName;
    }

}
