package com.aquaticplants.southernaquaticplantsfarm.dto.TM;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class CustomerTM {
    private String Id;
    private String Name;
    private String Address;
    private String Contact;
    private String Gmail;

    public CustomerTM(String id, String name) {
        this.Id = id;
        this.Name = name;
    }
}
