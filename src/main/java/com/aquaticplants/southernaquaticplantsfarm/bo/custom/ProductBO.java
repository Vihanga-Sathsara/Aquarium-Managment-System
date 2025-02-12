package com.aquaticplants.southernaquaticplantsfarm.bo.custom;

import com.aquaticplants.southernaquaticplantsfarm.bo.SuperBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.ProductsFormDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.ProductsFormTM;
import java.sql.SQLException;
import java.util.ArrayList;

public interface ProductBO extends SuperBO {
      ArrayList<ProductsFormTM> checkLowQuantity() throws SQLException, ClassNotFoundException;
      ArrayList<ProductsFormDTO> getAllProducts() throws SQLException, ClassNotFoundException;
      boolean saveProduct(ProductsFormDTO productsFormDTO) throws SQLException, ClassNotFoundException;
      boolean deleteProduct(String productID) throws SQLException, ClassNotFoundException;
      boolean updateProduct(ProductsFormDTO productsFormDTO) throws SQLException, ClassNotFoundException;
      String getNewProductID() throws SQLException, ClassNotFoundException;
}
