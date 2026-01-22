package com.aquaticplants.southernaquaticplantsfarm.bo.custom;

import com.aquaticplants.southernaquaticplantsfarm.Entity.OrderDetail;
import com.aquaticplants.southernaquaticplantsfarm.bo.SuperBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.BillingFormDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.OrderDetailsDTO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;


public interface OrderBO extends SuperBO {
   String generateNewOrderId() throws SQLException,ClassNotFoundException;
   boolean saveOrderDetails(BillingFormDTO billingFormDTO) throws SQLException, ClassNotFoundException;
   ArrayList<BillingFormDTO> getAllOrders() throws SQLException, ClassNotFoundException;
   ArrayList<OrderDetailsDTO> findProduct(String id) throws SQLException, ClassNotFoundException;
   double calculateTotalIncome() throws SQLException, ClassNotFoundException;
   int countOrder() throws SQLException, ClassNotFoundException;
   Map<String, Integer> getOrdersGroupedByDate() throws SQLException, ClassNotFoundException;
   OrderDetail getData(ArrayList<OrderDetailsDTO> orderDetailsDTOS);
}
