package com.aquaticplants.southernaquaticplantsfarm.bo.custom.impl;


import com.aquaticplants.southernaquaticplantsfarm.Entity.Order;
import com.aquaticplants.southernaquaticplantsfarm.Entity.OrderDetail;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.OrderBO;
import com.aquaticplants.southernaquaticplantsfarm.dao.DAOFactory;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.OrderDAO;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.OrderDetailDAO;
import com.aquaticplants.southernaquaticplantsfarm.db.DBConnection;
import com.aquaticplants.southernaquaticplantsfarm.dto.BillingFormDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.OrderDetailsDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.ProductDetailDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.ProductsFormDTO;


import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;

public class OrderBOImpl implements OrderBO {

    OrderDAO orderDAO = (OrderDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOType.ORDER);
    OrderDetailDAO orderDetailDAO = (OrderDetailDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOType.ORDERDETAIL);
    @Override
    public String generateNewOrderId() throws SQLException, ClassNotFoundException {
        return orderDAO.generateNewId();
    }

    @Override
    public boolean save(BillingFormDTO billingFormDTO) throws SQLException, ClassNotFoundException {
       Order order = new Order(billingFormDTO.getOrderID(),billingFormDTO.getOrderDate(),billingFormDTO.getTotalBill(),billingFormDTO.getCustomerID(),billingFormDTO.getOrderTime());
       return orderDAO.save(order);
    }

    @Override
    public ArrayList<OrderDetail> getData(ArrayList<OrderDetailsDTO> orderDetailsDTOS) throws SQLException, ClassNotFoundException {
        return null;
    }


    @Override
    public boolean saveOrderDetails(BillingFormDTO billingFormDTO) throws SQLException, ClassNotFoundException {
        Connection connection = null;
        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);

            Order order = new Order(billingFormDTO.getOrderID(),billingFormDTO.getOrderDate(),billingFormDTO.getTotalBill(),billingFormDTO.getCustomerID(),billingFormDTO.getOrderTime());
            boolean isOrderSaved = orderDAO.save(order);

            if (isOrderSaved) {
                System.out.println("Order Saved");

            ArrayList<OrderDetailsDTO> orderDetailsDTOS = billingFormDTO.getOrderDetailsDTOS();
            for (OrderDetailsDTO orderDetailsDTO : orderDetailsDTOS) {
                OrderDetail orderDetail = new OrderDetail();
                orderDetail.setOrderID(orderDetailsDTO.getOrderID());
                orderDetail.setProductID(orderDetailsDTO.getProductID());
                orderDetail.setQuantity(orderDetailsDTO.getQuantity());
                orderDetail.setTotalPrice(orderDetailsDTO.getTotalPrice());


                boolean isOrderDetailsSaved = orderDetailDAO.saveOrderDetailsList(orderDetail);
                System.out.println(isOrderDetailsSaved);

                if (isOrderDetailsSaved) {
                    connection.commit();
                    return true;
                }
            }
            }



            connection.rollback();
            return false;
        } catch (Exception e) {
            connection.rollback();
            return false;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    @Override
    public ArrayList<BillingFormDTO> getAllOrders() throws SQLException, ClassNotFoundException {
        ArrayList<Order> orders = orderDAO.getAll();
        ArrayList<BillingFormDTO> billingFormDTOS = new ArrayList<>();
        for (Order order : orders) {
            BillingFormDTO billingFormDTO = new BillingFormDTO();
            billingFormDTO.setOrderID(order.getOrderID());
            billingFormDTO.setOrderDate(order.getOrderDate());
            billingFormDTO.setTotalBill(order.getTotalBill());
            billingFormDTO.setCustomerID(order.getCustomerID());
            billingFormDTO.setOrderTime(order.getOrderTime());
            billingFormDTOS.add(billingFormDTO);
        }
        return billingFormDTOS;
    }

    @Override
    public ArrayList<OrderDetailsDTO> findProduct(String id) throws SQLException, ClassNotFoundException {
        ArrayList<OrderDetail> orderDetails = orderDetailDAO.findProduct(id);

        ArrayList<OrderDetailsDTO> orderDetailsDTOS = new ArrayList<>();
        for (OrderDetail orderDetail : orderDetails) {
            OrderDetailsDTO orderDetailsDTO = new OrderDetailsDTO();
            orderDetailsDTO.setOrderID(orderDetail.getOrderID());
            orderDetailsDTO.setProductID(orderDetail.getProductID());
            orderDetailsDTO.setProductName(orderDetail.getProductName());
            orderDetailsDTOS.add(orderDetailsDTO);
        }
        return orderDetailsDTOS;
    }

    @Override
    public double calculateTotalIncome() throws SQLException, ClassNotFoundException {
        return orderDetailDAO.calculateTotalIncome();
    }

    @Override
    public int countOrder() throws SQLException, ClassNotFoundException {
        return orderDetailDAO.countOrder();
    }

    @Override
    public Map<String, Integer> getOrdersGroupedByDate() throws SQLException, ClassNotFoundException {
        return orderDAO.getOrdersGroupedByDate();
    }


}
