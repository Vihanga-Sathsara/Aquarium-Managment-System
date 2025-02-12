package com.aquaticplants.southernaquaticplantsfarm.dto.TM;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class EmployeeTM{
   private String employeeID;
   private String employeeName;
   private String employeeAddress;
   private String employeeContact;
   private String employeeGmail;


   public EmployeeTM(String employeeName, String employeeId,String employeeGmail) {
      this.employeeName = employeeName;
      this.employeeID = employeeId;
      this.employeeGmail = employeeGmail;
   }


   public EmployeeTM(String employeeId,String employeeName) {
      this.employeeName = employeeName;
      this.employeeID = employeeId;
   }
}
