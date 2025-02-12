package com.aquaticplants.southernaquaticplantsfarm.dao;

import com.aquaticplants.southernaquaticplantsfarm.Entity.OrderDetail;
import com.aquaticplants.southernaquaticplantsfarm.Entity.Product;
import com.aquaticplants.southernaquaticplantsfarm.Entity.User;
import com.aquaticplants.southernaquaticplantsfarm.dto.OrderDetailsDTO;
import com.aquaticplants.southernaquaticplantsfarm.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class QueryDAOImpl implements QueryDAO {
    @Override
    public ArrayList<Product> getAllData() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT p.*, pd.supplierID FROM product p JOIN productsdetail pd ON p.productID = pd.productID");
        ArrayList<Product> products = new ArrayList<>();
        while (rst.next()) {
            Product product = new Product(
                    rst.getString("productID"),
                    rst.getString("productName"),
                    rst.getString("productType"),
                    rst.getInt("productQuantity"),
                    rst.getDouble("buyPrice"),
                    rst.getDouble("sellPrice"),
                    rst.getString("supplierID")
            );
            products.add(product);
        }
        return products;
    }

    public ArrayList<User> getAllUserData() throws SQLException,ClassNotFoundException{
        ResultSet rst = SQLUtil.execute("SELECT u.*,e.employeeID FROM user u LEFT JOIN employee e ON u.userID = e.userID");
        ArrayList<User> user = new ArrayList<>();

        while (rst.next()) {
            user.add(new User(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3),
                    rst.getString(4),
                    rst.getString(5),
                    rst.getString(6)
            ));
        }
        return user;
    }

    @Override
    public ArrayList<OrderDetail> findProduct(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT p.productName, od.productID, od.quantity, od.totalPrice FROM product p JOIN ordersdetail od ON p.productID = od.productID WHERE od.orderID = ?", id);

        ArrayList<OrderDetail> orderDetails = new ArrayList<>();

        while (rst.next()) {
            OrderDetail orderDetail = new OrderDetail(
                    rst.getString("productID"),
                    rst.getString("productName"),
                    rst.getInt("quantity"),
                    rst.getDouble("totalPrice")
            );

            orderDetails.add(orderDetail);
        }

        return orderDetails;
    }
}
