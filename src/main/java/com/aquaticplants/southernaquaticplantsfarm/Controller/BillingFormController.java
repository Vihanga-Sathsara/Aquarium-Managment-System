package com.aquaticplants.southernaquaticplantsfarm.Controller;

import com.aquaticplants.southernaquaticplantsfarm.Model.*;
import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.CustomerBO;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.OrderBO;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.ProductBO;
import com.aquaticplants.southernaquaticplantsfarm.db.DBConnection;
import com.aquaticplants.southernaquaticplantsfarm.dto.*;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.CartTM;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.CustomerTM;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.ProductsFormTM;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

public class BillingFormController implements Initializable {

    static double total = 0;
    static double totalBill = 0.0;

    private final ObservableList<CartTM> cartTMS = FXCollections.observableArrayList();

    private final ProductBO productBO = (ProductBO) BOFactory.getInstance().getBO(BOFactory.BOType.PRODUCT);
    private final OrderBO orderBO = (OrderBO) BOFactory.getInstance().getBO(BOFactory.BOType.ORDER);
    private final CustomerBO customerBO = (CustomerBO) BOFactory.getInstance().getBO(BOFactory.BOType.CUSTOMER);


    @FXML
    private JFXButton btnAdd;

    @FXML
    private JFXButton btnDelete;

    @FXML
    private JFXButton btnReset;


    @FXML
    private JFXButton btnUpdate;

    @FXML
    private TableColumn<CartTM, String> colProductID;

    @FXML
    private TableColumn<CartTM, String> colProductName;

    @FXML
    private TableColumn<CartTM, Double> colProductPrice;

    @FXML
    private TableColumn<CartTM, Integer> colProductQuantity;

    @FXML
    private TableColumn<CartTM, String> colProductType;

    @FXML
    private TableColumn<CartTM, Double> colTotalPrice;

    @FXML
    private Label lblCustomerID;

    @FXML
    private Label lblOrderID;

    @FXML
    private Label lblPrice;

    @FXML
    private Label lblProductID;

    @FXML
    private Label lblProductName;

    @FXML
    private Label lblTotalBill;

    @FXML
    private Label lblTotalPrice;

    @FXML
    private Label lblType;

    @FXML
    private TableView<CartTM> tblProducts;

    @FXML
    private JFXTextField txtProductQuantity;

    @FXML
    private TextField txtSearch;

    @FXML
    private TableView<ProductsFormTM> tblProduct;

    @FXML
    private TableColumn<ProductsFormTM, String> colProduct;

    @FXML
    private TableColumn<ProductsFormTM, String> colQty;

    @FXML
    private JFXButton btnSave;

    @FXML
    private TableView<CustomerTM> tblCustomer;

    @FXML
    private TableColumn<CustomerTM, String> colCustomerName;

    @FXML
    private JFXButton btnGenarate;

    @FXML
    private JFXTextField txtOrder;

    @FXML
    void btnGenarateOnAction(ActionEvent event) throws JRException, SQLException, ClassNotFoundException {
        printBill();
        txtOrder.setText("");
    }

    @FXML
    void tblCustomerOnClicked(MouseEvent event) {
        CustomerTM selectedCustomer = tblCustomer.getSelectionModel().getSelectedItem();

        if (selectedCustomer != null) {
            lblCustomerID.setText(String.valueOf(selectedCustomer.getId()));
        }
    }


    @FXML
    void OnclickedProductTable(MouseEvent event) {
        CartTM selectedItem = tblProducts.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {

            lblProductID.setText(selectedItem.getProductID());
            lblProductName.setText(selectedItem.getProductName());
            lblType.setText(selectedItem.getProductType());
            lblPrice.setText(String.valueOf(selectedItem.getPrice()));
            txtProductQuantity.setText(String.valueOf(selectedItem.getQuantity()));

            btnDelete.setDisable(false);
            btnUpdate.setDisable(false);
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {

        CartTM selectedItem = tblProducts.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            cartTMS.remove(selectedItem);
            totalBill -= selectedItem.getPrice() * selectedItem.getQuantity();
            lblTotalBill.setText(String.valueOf(totalBill));
            refreshPage();
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        refreshPage();
    }

    @FXML
    void btnAddOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        ProductsFormTM selectedProduct = tblProduct.getSelectionModel().getSelectedItem();

        if (selectedProduct != null) {

            int qty = selectedProduct.getQuantity();
            int quantity = Integer.parseInt(txtProductQuantity.getText());


                if (quantity == 0 || quantity > qty || quantity < 0) {
                    new Alert(Alert.AlertType.ERROR, "Please enter the valid product quantity...!").show();
                    return;
                }

                double unitPrice = selectedProduct.getSellPrice();
                double totalPrice = unitPrice * quantity;

                CartTM cartTM = new CartTM(
                        selectedProduct.getProductID(),
                        selectedProduct.getProductName(),
                        selectedProduct.getProductType(),
                        quantity,
                        unitPrice,
                        totalPrice
                );

                cartTMS.add(cartTM);


                totalBill = totalBill + totalPrice;
                lblTotalBill.setText(String.valueOf(totalBill));


                tblProducts.setItems(cartTMS);
                txtProductQuantity.clear();

        } else {
            new Alert(Alert.AlertType.ERROR, "Please select a product to add to cart.").show();
        }

    }


    @FXML
    void btnUpdateOnUpdate(ActionEvent event) {

        CartTM selectedItem = tblProducts.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            try {
                int updatedQuantity = Integer.parseInt(txtProductQuantity.getText());
                double price = selectedItem.getPrice();
                double newTotal = price * updatedQuantity;

                totalBill = totalBill - selectedItem.getTotalPrice() + newTotal;
                lblTotalBill.setText(String.valueOf(totalBill));

                selectedItem.setQuantity(updatedQuantity);
                selectedItem.setTotalPrice(newTotal);

                tblProducts.refresh();
                refreshPage();

            } catch (NumberFormatException e) {
                new Alert(Alert.AlertType.ERROR, "Please enter a valid quantity.").show();
            } catch (SQLException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colProduct.setCellValueFactory(new PropertyValueFactory<>("productName"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        lblTotalBill.setText(String.valueOf(totalBill));
        try {
            refreshPage();
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        colProductID.setCellValueFactory(new PropertyValueFactory<>("productID"));
        colProductName.setCellValueFactory(new PropertyValueFactory<>("productName"));
        colProductType.setCellValueFactory(new PropertyValueFactory<>("productType"));
        colProductPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colProductQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colTotalPrice.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));

        tblProducts.setItems(cartTMS);

        btnDelete.setDisable(true);
        btnUpdate.setDisable(true);


        try {
            ArrayList<CustomerDTO> customerDTOS = customerBO.getCustomerName();
            ObservableList<CustomerTM> customerTMS = FXCollections.observableArrayList();
            for (CustomerDTO customerDTO : customerDTOS) {
                CustomerTM customerTM = new CustomerTM(
                        customerDTO.getId(),
                        customerDTO.getName()
                );
                customerTMS.add(customerTM);

            }
            tblCustomer.setItems(customerTMS);

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

     colCustomerName.setCellValueFactory(new PropertyValueFactory<>("Name"));

    }

    @FXML
    void tblProductOnMouseClicked(MouseEvent event) {

        ProductsFormTM selectedProduct = tblProduct.getSelectionModel().getSelectedItem();

        if (selectedProduct != null) {

            lblProductID.setText(selectedProduct.getProductID());
            lblProductName.setText(selectedProduct.getProductName());
            lblType.setText(selectedProduct.getProductType());
            lblPrice.setText(String.valueOf(selectedProduct.getSellPrice()));

            btnDelete.setDisable(false);
            btnUpdate.setDisable(false);
        }
    }

    private void refreshTable() throws SQLException, ClassNotFoundException {
        ArrayList<ProductsFormDTO> productsFormDtos = productBO.getAllProducts();
        ObservableList<ProductsFormTM> productsFormTMS = FXCollections.observableArrayList();

        for (ProductsFormDTO productsFormDTO : productsFormDtos) {
            ProductsFormTM productsFormTM = new ProductsFormTM(
                    productsFormDTO.getProductID(),
                    productsFormDTO.getProductName(),
                    productsFormDTO.getProductType(),
                    productsFormDTO.getQuantity(),
                    productsFormDTO.getSellPrice()
            );

            productsFormTMS.add(productsFormTM);
        }
        tblProduct.setItems(productsFormTMS);
    }

    private void refreshPage() throws SQLException, ClassNotFoundException {
        refreshTable();

        String nextOrderID = generateNewOrderID();
        lblOrderID.setText(nextOrderID);

        lblCustomerID.setText("");
        lblProductID.setText("");
        lblProductName.setText("");
        lblType.setText("");
        lblPrice.setText("");
        txtProductQuantity.setText("");
        lblTotalBill.setText(String.valueOf("0.0"));
        total = 0.0;
    }

    @FXML
    boolean btnSaveOnAction(ActionEvent event) throws SQLException, ClassNotFoundException, JRException {
        Connection connection = null;
        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);

            String orderID = lblOrderID.getText();
            String date = LocalDate.now().toString();
            double totalBill = Double.parseDouble(lblTotalBill.getText());
            String customerID = lblCustomerID.getText();
            String time = LocalTime.now().truncatedTo(ChronoUnit.SECONDS).format(DateTimeFormatter.ofPattern("HH:mm:ss"));

            if (tblProducts.getItems().isEmpty()) {
                new Alert(Alert.AlertType.ERROR, "Please add items to the cart!").show();
                return false;
            }

            if(lblCustomerID.getText().isEmpty()){
                new Alert(Alert.AlertType.ERROR, "Please select customer for place order..!").show();
                return false;
            }

            ArrayList<OrderDetailsDTO> orderDetailsDTOS = new ArrayList<>();

            for(CartTM cartTM : cartTMS) {

                OrderDetailsDTO orderDetailsDTO = new OrderDetailsDTO(
                        orderID,
                        cartTM.getProductID(),
                        cartTM.getQuantity(),
                        cartTM.getTotalPrice()
                );
                orderDetailsDTOS.add(orderDetailsDTO);

            }

            BillingFormDTO billingFormDTO = new BillingFormDTO(orderID, date, totalBill, customerID, time);
            billingFormDTO.setOrderDetailsDTOS(orderDetailsDTOS);
            boolean isOrderSaved = orderBO.saveOrderDetails(billingFormDTO);


            if (isOrderSaved) {
                cartTMS.clear();
                new Alert(Alert.AlertType.INFORMATION, "Order saved..!").show();
                refreshPage();
                connection.commit();

            }
                new Alert(Alert.AlertType.INFORMATION, "Order not saved..!").show();
                connection.rollback(); // 3
                return false;
        } catch (Exception e) {
            return false;
        } finally {
            connection.setAutoCommit(true); // 4
        }
    }

    public void printBill() throws SQLException, ClassNotFoundException, JRException {
        JasperReport jasperReport = JasperCompileManager.compileReport(getClass().getResourceAsStream("/Report/OrderDetailsReport.jrxml"));
        Connection connection = DBConnection.getInstance().getConnection();
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("orderIDReport", txtOrder.getText());
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, connection);
        JasperViewer.viewReport(jasperPrint, false);
    }

    public String generateNewOrderID(){
        try {

            String lastId = orderBO.generateNewOrderId();
            if (lastId != null) {
                String substring = lastId.substring(2);
                int i = Integer.parseInt(substring);
                int newIdIndex = i + 1;
                return String.format("O%03d", newIdIndex);
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return "O001";
    }

}
