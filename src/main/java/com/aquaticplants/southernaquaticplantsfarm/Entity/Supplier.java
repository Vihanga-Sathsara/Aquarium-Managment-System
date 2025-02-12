package com.aquaticplants.southernaquaticplantsfarm.Entity;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Supplier implements Serializable {

    private String Id;
    private String Name;
    private String Address;
    private String Contact;

}
