package com.aquaticplants.southernaquaticplantsfarm.bo.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Supplier;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.SupplierBO;
import com.aquaticplants.southernaquaticplantsfarm.dao.DAOFactory;
import com.aquaticplants.southernaquaticplantsfarm.dao.SQLUtil;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.ProductsDetailDAO;
import com.aquaticplants.southernaquaticplantsfarm.db.DBConnection;
import com.aquaticplants.southernaquaticplantsfarm.dto.SupplierDTO;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.SupplierDAO;

public class SupplierBOImpl implements SupplierBO {

    SupplierDAO supplierDAO = (SupplierDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOType.SUPPLIER);
    ProductsDetailDAO productsDetailDAO = (ProductsDetailDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOType.PRODUCTDETAIL);
    @Override
    public ArrayList<SupplierDTO> getAllSuppliers() throws SQLException, ClassNotFoundException {

        ArrayList<Supplier> suppliers = supplierDAO.getAll();
        ArrayList<SupplierDTO> supplierDTOs = new ArrayList<>();
        for (Supplier supplier : suppliers) {
            SupplierDTO supplierDTO = new SupplierDTO();
             supplierDTO.setId(supplier.getId());
             supplierDTO.setName(supplier.getName());
             supplierDTO.setAddress(supplier.getAddress());
             supplierDTO.setContact(supplier.getContact());

             supplierDTOs.add(supplierDTO);

        }
        return supplierDTOs;
    }

    @Override
    public boolean saveSupplier(SupplierDTO supplierDTO) throws SQLException, ClassNotFoundException {
        Supplier supplier = new Supplier(supplierDTO.getId(), supplierDTO.getName(), supplierDTO.getAddress(), supplierDTO.getContact());
        return supplierDAO.save(supplier);
    }

    @Override
    public boolean deleteSupplier(String supplierID) throws SQLException, ClassNotFoundException {
        Connection connection = null;

        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);
            boolean isProductDetailDelete = productsDetailDAO.updateSupplierID(supplierID);

            if(isProductDetailDelete){
                boolean isDelete =   supplierDAO.delete(supplierID);
                if(isDelete){
                    connection.commit();
                    return true;
                }
            }
            connection.rollback();
            return false;
        }catch (Exception e) {
            connection.rollback();
            return false;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    @Override
    public boolean updateSupplier(SupplierDTO supplierDTO) throws SQLException, ClassNotFoundException {
        Supplier supplier = new Supplier(supplierDTO.getId(), supplierDTO.getName(), supplierDTO.getAddress(), supplierDTO.getContact());
        return supplierDAO.update(supplier);
    }

    @Override
    public String getNewSupplierID() throws SQLException, ClassNotFoundException {
        return supplierDAO.generateNewId();
    }

}
