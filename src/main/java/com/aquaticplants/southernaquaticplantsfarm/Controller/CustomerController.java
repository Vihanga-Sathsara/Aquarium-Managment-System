package com.aquaticplants.southernaquaticplantsfarm.Controller;


import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.CustomerBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.CustomerDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.CustomerTM;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.Initializable;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class CustomerController implements Initializable {

    private final CustomerBO customerBO = (CustomerBO) BOFactory.getInstance().getBO(BOFactory.BOType.CUSTOMER);

    @FXML
    private JFXButton btnDelete;

    @FXML
    private JFXButton btnReset;

    @FXML
    private JFXButton btnSave;

    @FXML
    private JFXButton btnUpdate;

    @FXML
    private TableColumn<CustomerTM, String> colAddress;

    @FXML
    private TableColumn<CustomerTM, Integer> colContact;

    @FXML
    private TableColumn<CustomerTM, String> colCusstomerID;

    @FXML
    private TableColumn<CustomerTM, String> colGmail;

    @FXML
    private TableColumn<CustomerTM, String> colName;

    @FXML
    private Label lblCustomerID;

    @FXML
    private TableView<CustomerTM> tblCustomer;

    @FXML
    private JFXTextField txtAddress;

    @FXML
    private JFXTextField txtContact;

    @FXML
    private JFXTextField txtGmail;

    @FXML
    private JFXTextField txtName;

    @FXML
    void EmployeeOnclickedTable(MouseEvent event) {

        CustomerTM selectedCustomer = tblCustomer.getSelectionModel().getSelectedItem();

        if (selectedCustomer != null) {
            lblCustomerID.setText(selectedCustomer.getId());
            txtName.setText(selectedCustomer.getName());
            txtAddress.setText(selectedCustomer.getAddress());
            txtContact.setText(selectedCustomer.getContact());
            txtGmail.setText(selectedCustomer.getGmail());

            btnDelete.setDisable(false);
            btnUpdate.setDisable(false);
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String Id = lblCustomerID.getText();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this customer?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> buttonType = alert.showAndWait();

        if (buttonType.get() == ButtonType.YES) {

            boolean isDeleted = customerBO.deleteCustomer(Id);

            if (isDeleted) {
                new Alert(Alert.AlertType.INFORMATION, "Customer deleted...!").show();
                refreshPage();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to delete Customer...!").show();
            }
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        refreshPage();
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String ID = lblCustomerID.getText();
        String Name = txtName.getText();
        String Address = txtAddress.getText();
        String Contact = txtContact.getText();
        String Gmail = txtGmail.getText();

        String nameandaddressPattern = "^[A-Za-z ]+$";
        String emailPattern = "^[\\w!#$%&'*+/=?`{|}~^-]+(?:\\.[\\w!#$%&'*+/=?`{|}~^-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,6}$";
        String phonePattern = "^(\\d+)||((\\d+\\.)(\\d){2})$";

        boolean isValidName =  Name.matches(nameandaddressPattern);
        boolean isValidAddress = Address.matches(nameandaddressPattern);
        boolean isValidContact = Contact.matches(phonePattern);
        boolean isValidGmail = Gmail.matches(emailPattern);


        if (isValidName && isValidAddress && isValidContact && isValidGmail) {
            CustomerDTO customerDTO = new CustomerDTO(ID, Name, Address, Contact, Gmail);

            boolean isSaved = customerBO.saveCustomer(customerDTO);

            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Customer saved...!").show();
                refreshPage();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to save Customer...!").show();
            }

        }
    }

    @FXML
    void btnUpdateOnUpdate(ActionEvent event) throws SQLException, ClassNotFoundException {
        String ID = lblCustomerID.getText();
        String Name = txtName.getText();
        String Address = txtAddress.getText();
        String Contact = txtContact.getText();
        String Gmail = txtGmail.getText();

        CustomerDTO customerDTO = new CustomerDTO(ID, Name, Address, Contact, Gmail);

        boolean isUpdate = customerBO.updateCustomer(customerDTO);


        if (isUpdate) {
            new Alert(Alert.AlertType.INFORMATION, "Customer updated...!").show();
            refreshPage();
        }else {
            new Alert(Alert.AlertType.ERROR, "Fail to update Customer...!").show();
        }

    }

    @FXML
    void txtEmployeeAddressOnKeyTyped(KeyEvent event) {
        String nameAndAddressPattern = "^[A-Za-z ]+$";
        if (txtAddress.getText().matches(nameAndAddressPattern)) {
            txtAddress.setStyle(txtAddress.getStyle() + "-jfx-focus-color: #7367F0;");
        }else{
            txtAddress.setStyle(txtAddress.getStyle() + "-jfx-focus-color: red;");
        }
    }

    @FXML
    void txtEmployeeContactOnKeyTyped(KeyEvent event) {
        String phonePattern = "^(\\d+)||((\\d+\\.)(\\d){2})$";
        if (txtContact.getText().matches(phonePattern)) {
            txtContact.setStyle(txtContact.getStyle() + "-jfx-focus-color: #7367F0;");
        }else{
            txtContact.setStyle(txtContact.getStyle() + "-jfx-focus-color: red;");
        }
    }

    @FXML
    void txtEmployeeGmailOnKeyTyped(KeyEvent event) {
        String emailPattern = "^[\\w!#$%&'*+/=?`{|}~^-]+(?:\\.[\\w!#$%&'*+/=?`{|}~^-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,6}$";
        if (txtGmail.getText().matches(emailPattern)) {
            txtGmail.setStyle(txtGmail.getStyle() + "-jfx-focus-color: #7367F0;");
        }else{
            txtGmail.setStyle(txtGmail.getStyle() + "-jfx-focus-color: red;");
        }
    }

    @FXML
    void txtEmployeeNameOnKeyTyped(KeyEvent event) {
        String nameAndAddressPattern = "^[A-Za-z ]+$";
        if (txtName.getText().matches(nameAndAddressPattern)) {
            txtName.setStyle(txtName.getStyle() + "-jfx-focus-color: #7367F0;");
        }else{
            txtName.setStyle(txtName.getStyle() + "-jfx-focus-color: red;");
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        colCusstomerID.setCellValueFactory(new PropertyValueFactory<>("Id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("Name"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("Address"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("Contact"));
        colGmail.setCellValueFactory(new PropertyValueFactory<>("Gmail"));

        try {
            refreshPage();
        }  catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void refreshTable() throws SQLException, ClassNotFoundException {

        ArrayList<CustomerDTO> customerDTOS = customerBO.getAllCustomers();
        ObservableList<CustomerTM> customerTMS = FXCollections.observableArrayList();

        for (CustomerDTO customerDTO : customerDTOS) {
            CustomerTM customerTM = new CustomerTM(

                    customerDTO.getId(),
                    customerDTO.getName(),
                    customerDTO.getAddress(),
                    customerDTO.getContact(),
                    customerDTO.getGmail()
            );
            customerTMS.add(customerTM);

        }
        tblCustomer.setItems(customerTMS);

    }

    private void refreshPage() throws SQLException, ClassNotFoundException {
        refreshTable();
        resetStyle();

        String nextcustomerID = generateNewId();
        lblCustomerID.setText(nextcustomerID);
        txtName.setText("");
        txtAddress.setText("");
        txtContact.setText("");
        txtGmail.setText("");


        btnSave.setDisable(false);

        btnDelete.setDisable(true);
        btnUpdate.setDisable(true);
    }

    private void resetStyle(){
        txtName.setStyle("");
        txtAddress.setStyle("");
        txtContact.setStyle("");
        txtGmail.setStyle("");
    }

    private String generateNewId() {
        try {

            String lastId =customerBO.getNewCustomerID();
            if (lastId != null) {
                String substring = lastId.substring(2);
                int i = Integer.parseInt(substring);
                int newIdIndex = i + 1;
                return String.format("CU%03d", newIdIndex);
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return "CU001";
    }
}
