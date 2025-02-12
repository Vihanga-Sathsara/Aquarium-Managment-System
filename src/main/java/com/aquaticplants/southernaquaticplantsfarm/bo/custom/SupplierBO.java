package com.aquaticplants.southernaquaticplantsfarm.bo.custom;

import com.aquaticplants.southernaquaticplantsfarm.bo.SuperBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.SupplierDTO;


import java.sql.SQLException;
import java.util.ArrayList;

public interface SupplierBO extends SuperBO {
    ArrayList<SupplierDTO> getAllSuppliers() throws SQLException, ClassNotFoundException;
    boolean saveSupplier(SupplierDTO supplierDTO) throws SQLException, ClassNotFoundException;
    boolean deleteSupplier(String supplierID) throws SQLException, ClassNotFoundException;
    boolean updateSupplier(SupplierDTO supplierDTO) throws SQLException, ClassNotFoundException;
    String getNewSupplierID() throws SQLException, ClassNotFoundException;
}
