package com.aquaticplants.southernaquaticplantsfarm.bo.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Product;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.ProductBO;
import com.aquaticplants.southernaquaticplantsfarm.dao.DAOFactory;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.ProductFormDAO;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.ProductsDetailDAO;
import com.aquaticplants.southernaquaticplantsfarm.db.DBConnection;
import com.aquaticplants.southernaquaticplantsfarm.dto.ProductsFormDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.ProductsFormTM;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductBOImpl implements ProductBO {

    ProductFormDAO productFormDAO = (ProductFormDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOType.PRODUCT);
    ProductsDetailDAO productsDetailDAO = (ProductsDetailDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOType.PRODUCTDETAIL);

    @Override
    public ArrayList<ProductsFormTM> checkLowQuantity() throws SQLException, ClassNotFoundException {

          ArrayList<Product> products = productFormDAO.checkQuantity();
          ArrayList<ProductsFormTM> productsFormTMs = new ArrayList<>();

          for (Product product : products) {
              ProductsFormTM productsFormTM = new ProductsFormTM();
              productsFormTM.setProductID(product.getProductID());
              productsFormTM.setProductName(product.getProductName());
              productsFormTM.setQuantity(product.getQuantity());
              productsFormTMs.add(productsFormTM);
          }
        return productsFormTMs;
    }

    @Override
    public ArrayList<ProductsFormDTO> getAllProducts() throws SQLException, ClassNotFoundException {
        ArrayList<Product> products = productFormDAO.getAll();
        ArrayList<ProductsFormDTO> productsFormDTOs = new ArrayList<>();
        for (Product product : products) {
            ProductsFormDTO productsFormDTO = new ProductsFormDTO();
            productsFormDTO.setProductID(product.getProductID());
            productsFormDTO.setProductName(product.getProductName());
            productsFormDTO.setProductType(product.getProductType());
            productsFormDTO.setQuantity(product.getQuantity());
            productsFormDTO.setSellPrice(product.getSellPrice());
            productsFormDTO.setBuyPrice(product.getBuyPrice());
            productsFormDTO.setSupplier(product.getSupplier());

            productsFormDTOs.add(productsFormDTO);
        }
        return productsFormDTOs;
    }

    @Override
    public boolean saveProduct(ProductsFormDTO productsFormDTO) throws SQLException {
        Product product = new Product(productsFormDTO.getProductID(), productsFormDTO.getProductName(), productsFormDTO.getProductType(), productsFormDTO.getQuantity(), productsFormDTO.getBuyPrice(),productsFormDTO.getSellPrice(), productsFormDTO.getSupplier());

        Connection connection = null;

        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);
            boolean isSaved =  productFormDAO.save(product);

            if(isSaved){
                boolean isProductDetailSaved =  productsDetailDAO.save(product);

                if(isProductDetailSaved){
                    connection.commit();
                    return true;
                }
            }
            connection.rollback();
            return false;
        }catch (Exception e) {
            assert connection != null;
            connection.rollback();
            return false;
        } finally {
            assert connection != null;
            connection.setAutoCommit(true);
        }
    }

    @Override
    public boolean deleteProduct(String productID) throws SQLException{
        Connection connection = null;
        try {

            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);

            boolean isProductDeleted = productsDetailDAO.delete(productID);

            if (isProductDeleted) {
                return productFormDAO.delete(productID);
            }
            connection.rollback();
            return false;
        } catch (Exception e) {
            assert connection != null;
            connection.rollback();
            return false;
        } finally {
            assert connection != null;
            connection.setAutoCommit(true);
        }
    }

    @Override
    public boolean updateProduct(ProductsFormDTO productsFormDTO) throws SQLException, ClassNotFoundException {
        Product product = new Product(productsFormDTO.getProductID(), productsFormDTO.getProductName(), productsFormDTO.getProductType(), productsFormDTO.getQuantity(), productsFormDTO.getBuyPrice(),productsFormDTO.getSellPrice(), productsFormDTO.getSupplier());

        Connection connection = null;
        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);

            boolean isProductDetailUpdate = productsDetailDAO.update(product);

            if (isProductDetailUpdate) {

                boolean isProductUpdate =  productsDetailDAO.update(product);
                if (isProductUpdate) {
                    connection.commit();
                    return true;
                }
            }
            connection.rollback();
            return false;
        } catch (Exception e) {
            assert connection != null;
            connection.rollback();
            return false;
        } finally {
            assert connection != null;
            connection.setAutoCommit(true);
        }


    }

    @Override
    public String getNewProductID() throws SQLException, ClassNotFoundException {
        return productFormDAO.generateNewId();
    }

}
