package com.aquaticplants.southernaquaticplantsfarm.dao.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.dao.QueryDAOImpl;
import com.aquaticplants.southernaquaticplantsfarm.dao.SQLUtil;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.ProductFormDAO;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import com.aquaticplants.southernaquaticplantsfarm.Entity.Product;

public class ProductFormDAOImpl implements ProductFormDAO {

    QueryDAOImpl queryDAOImpl = new QueryDAOImpl();

    public ArrayList<Product> checkQuantity() {
        try {
            ResultSet rst = SQLUtil.execute( "SELECT productID,productName,productQuantity FROM product WHERE productQuantity < 10 AND productQuantity > 0 " );

            ArrayList<Product> products = new ArrayList<>();

            while (rst.next()) {
                Product product = new Product(
                        rst.getString(1),
                        rst.getString(2),
                        rst.getInt(4)
                );
                products.add(product);
            }
            return products;
        } catch (Exception e) {
            return null;
        }

    }

    @Override
    public boolean reduceQty(int Quantity, String productID) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute(
                "UPDATE product SET productQuantity = productQuantity - ? WHERE productID = ? ",
                Quantity, productID
        );
    }

    @Override
    public ArrayList<Product> getAll() throws SQLException, ClassNotFoundException {
        return queryDAOImpl.getAllData();
    }

    @Override
    public boolean save(Product product) throws SQLException, ClassNotFoundException {

        return SQLUtil.execute("INSERT INTO product VALUES (?,?,?,?,?,?)",product.getProductID(),product.getProductName(),product.getProductType(),product.getQuantity(),product.getBuyPrice(),product.getSellPrice());

    }


    @Override
    public boolean update(Product product) throws SQLException, ClassNotFoundException{

                return  SQLUtil.execute("UPDATE product SET productName = ?, productType = ?, productQuantity = ?,BuyPrice = ?, sellPrice = ?  WHERE productID = ?",
                        product.getProductName(),
                        product.getProductType(),
                        product.getQuantity(),
                        product.getBuyPrice(),
                        product.getSellPrice(),
                        product.getProductID()
                );
    }

    @Override
    public boolean delete(String productID) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("DELETE FROM product WHERE productID = ?",productID);
    }


    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT productID FROM product ORDER BY productID DESC LIMIT 1");

        if (rst.next()) {
            return rst.getString(1);
        }
        return null;

    }

}
