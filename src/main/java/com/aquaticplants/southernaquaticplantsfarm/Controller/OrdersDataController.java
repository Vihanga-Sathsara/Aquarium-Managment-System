package com.aquaticplants.southernaquaticplantsfarm.Controller;

import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.OrderBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.BillingFormDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.OrderDetailsDTO;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import javafx.event.ActionEvent;
import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class OrdersDataController implements Initializable {

    OrderBO orderBO  = (OrderBO) BOFactory.getInstance().getBO(BOFactory.BOType.ORDER);

    @FXML
    private TableColumn<BillingFormDTO, Double> colBill;

    @FXML
    private TableColumn<BillingFormDTO, String> colCusId;

    @FXML
    private TableColumn<BillingFormDTO, Date> colDate;

    @FXML
    private TableColumn<BillingFormDTO, String> colId;

    @FXML
    private TableColumn<BillingFormDTO, Time> colTime;

    @FXML
    private TableView<BillingFormDTO> tblOrders;

    @FXML
    private JFXButton btnSearch;

    @FXML
    private TableColumn<OrderDetailsDTO, String> colProductID;

    @FXML
    private TableColumn<OrderDetailsDTO, String> colProductName;

    @FXML
    private TableColumn<OrderDetailsDTO, Integer> colProductQty;

    @FXML
    private TableColumn<OrderDetailsDTO, Double> colProductTotalPrice;

    @FXML
    private TableView<OrderDetailsDTO> tblOrderProductDetail;

    @FXML
    private JFXTextField txtOrderid;



    @FXML
    void btnSearchOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {

        String orderid = txtOrderid.getText();

        ArrayList<OrderDetailsDTO> orderDetailsDTOS = orderBO.findProduct(orderid);

        colProductID.setCellValueFactory(new PropertyValueFactory<>("productID"));
        colProductName.setCellValueFactory(new PropertyValueFactory<>("productName"));
        colProductQty.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colProductTotalPrice.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));

        tblOrderProductDetail.getItems().setAll(orderDetailsDTOS);
    }

    @FXML
    void tblOrderProductDetailOnMouseClicked(MouseEvent event) {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        colId.setCellValueFactory(new PropertyValueFactory<>("orderID"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("orderDate"));
        colCusId.setCellValueFactory(new PropertyValueFactory<>("customerID"));
        colBill.setCellValueFactory(new PropertyValueFactory<>("totalBill"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("orderTime"));

        try {
            refreshTable();
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void refreshTable() throws SQLException, ClassNotFoundException {
        ArrayList<BillingFormDTO> billingFormDTOS = orderBO.getAllOrders();
        ObservableList<BillingFormDTO> billingFormDTOS1 = FXCollections.observableArrayList();

        for (BillingFormDTO billingFormDTO : billingFormDTOS) {
            BillingFormDTO billingFormDTO1 = new BillingFormDTO(

                    billingFormDTO.getOrderID(),
                    billingFormDTO.getOrderDate(),
                    billingFormDTO.getTotalBill(),
                    billingFormDTO.getCustomerID(),
                    billingFormDTO.getOrderTime()
            );

            billingFormDTOS1.add(billingFormDTO1);
        }
        tblOrders.setItems(billingFormDTOS1);
    }
}
