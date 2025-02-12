package com.aquaticplants.southernaquaticplantsfarm.Controller;

import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.SupplierBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.SupplierDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.SupplierTM;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class SupplierController implements Initializable {

    private final SupplierBO supplierBO = (SupplierBO) BOFactory.getInstance().getBO(BOFactory.BOType.SUPPLIER);

    @FXML
    private JFXButton btnDelete;

    @FXML
    private JFXButton btnReset;

    @FXML
    private JFXButton btnSave;

    @FXML
    private JFXButton btnUpdate;

    @FXML
    private TableColumn<SupplierTM, String> colAddress;

    @FXML
    private TableColumn<SupplierTM, Integer> colContact;

    @FXML
    private TableColumn<SupplierTM, String> colID;

    @FXML
    private TableColumn<SupplierTM, String> colName;

    @FXML
    private Label lblID;

    @FXML
    private TableView<SupplierTM> tblSupplier;

    @FXML
    private JFXTextField txtAddress;

    @FXML
    private JFXTextField txtContact;

    @FXML
    private JFXTextField txtName;

    @FXML
    void SupplierOnclickedTable(MouseEvent event) {
        SupplierTM selectedSupplier = tblSupplier.getSelectionModel().getSelectedItem();

        if (selectedSupplier != null) {
            lblID.setText(selectedSupplier.getId());
            txtName.setText(selectedSupplier.getName());
            txtAddress.setText(selectedSupplier.getAddress());
            txtContact.setText(selectedSupplier.getContact());

            btnSave.setDisable(true);
            btnDelete.setDisable(false);
            btnUpdate.setDisable(false);
            btnReset.setDisable(false);
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String Id = lblID.getText();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this supplier? Deleting the supplier will also remove all associated products. This action cannot be undone.", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> buttonType = alert.showAndWait();

        if (buttonType.get() == ButtonType.YES) {

            boolean isDeleted = supplierBO.deleteSupplier(Id);

            if (isDeleted) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier deleted...!").show();
                refreshPage();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to delete Supplier...!").show();
            }
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        refreshPage();
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String ID = lblID.getText();
        String Name = txtName.getText();
        String Address = txtAddress.getText();
        String Contact = txtContact.getText();

        String namePattern = "^[A-Za-z ]+$";
        String addressPattern = "^[A-Za-z0-9]+$";
        String phonePattern = "^(\\+?\\d{1,3}[- ]?)?\\d{10}$";

        boolean isValidName =  Name.matches(namePattern);
        boolean isValidAddress = Address.matches(addressPattern);
        boolean isValidContact = Contact.matches(phonePattern);


        if (isValidName && isValidAddress && isValidContact) {

            SupplierDTO supplierDTO = new SupplierDTO(ID, Name, Address, Contact);
            boolean isSaved = supplierBO.saveSupplier(supplierDTO);

            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier saved...!").show();
                refreshPage();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to save Supplier...!").show();
            }

        }else {
            new Alert(Alert.AlertType.ERROR, "Please,check your details...!").show();
        }
    }

    @FXML
    void btnUpdateOnUpdate(ActionEvent event) throws SQLException, ClassNotFoundException {
        String ID = lblID.getText();
        String Name = txtName.getText();
        String Address = txtAddress.getText();
        String Contact = txtContact.getText();

        SupplierDTO supplierDTO = new SupplierDTO(ID, Name, Address, Contact);

        boolean isUpdate = supplierBO.updateSupplier(supplierDTO);


        if (isUpdate) {
            new Alert(Alert.AlertType.INFORMATION, "Supplier updated...!").show();
            refreshPage();
        }else {
            new Alert(Alert.AlertType.ERROR, "Fail to update Supplier...!").show();
        }

    }

    @FXML
    void txtAddressOnKeyTyped(KeyEvent event) {
        String addressPattern = "^[A-Za-z0-9]+$";
        if (txtAddress.getText().matches(addressPattern)) {
            txtAddress.setStyle(txtAddress.getStyle() + "-jfx-focus-color: #7367F0;");
        }else{
            txtAddress.setStyle(txtAddress.getStyle() + "-jfx-focus-color: red;");
        }
    }

    @FXML
    void txtContactOnKeyTyped(KeyEvent event) {
        String phonePattern = "^(\\+?\\d{1,3}[- ]?)?\\d{10}$";
        if (txtContact.getText().matches(phonePattern)) {
            txtContact.setStyle(txtContact.getStyle() + "-jfx-focus-color: #7367F0;");
        }else{
            txtContact.setStyle(txtContact.getStyle() + "-jfx-focus-color: red;");
        }
    }

    @FXML
    void txtNameOnKeyTyped(KeyEvent event) {
        String namePattern = "^[A-Za-z ]+$";
        if (txtName.getText().matches(namePattern)) {
            txtName.setStyle(txtName.getStyle() + "-jfx-focus-color: #7367F0;");
        }else{
            txtName.setStyle(txtName.getStyle() + "-jfx-focus-color: red;");
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colID.setCellValueFactory(new PropertyValueFactory<>("Id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("Name"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("Address"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("Contact"));

        try {
            refreshPage();
        }  catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void refreshTable() throws SQLException, ClassNotFoundException {

        ArrayList<SupplierDTO> supplierDTOS = supplierBO.getAllSuppliers();
        ObservableList<SupplierTM> supplierTMS = FXCollections.observableArrayList();

        for (SupplierDTO supplierDTO : supplierDTOS) {
            SupplierTM supplierTM = new SupplierTM(

                    supplierDTO.getId(),
                    supplierDTO.getName(),
                    supplierDTO.getAddress(),
                    supplierDTO.getContact()
            );
            supplierTMS.add(supplierTM);
        }
        tblSupplier.setItems(supplierTMS);
    }

    private void refreshPage() throws SQLException, ClassNotFoundException {
        refreshTable();
        resetStyle();

        String nextSupplierID = getNextSupplierID();
        lblID.setText(nextSupplierID);
        txtName.setText("");
        txtAddress.setText("");
        txtContact.setText("");


        btnSave.setDisable(false);

        btnDelete.setDisable(true);
        btnUpdate.setDisable(true);
    }

    private void resetStyle(){
        txtName.setStyle("");
        txtAddress.setStyle("");
        txtContact.setStyle("");
    }

    private String getNextSupplierID() {
        try {
            String lastId = supplierBO.getNewSupplierID();
            if (lastId != null) {
                String substring = lastId.substring(1);
                int i = Integer.parseInt(substring);
                int newIdIndex = i + 1;
                return String.format("S%03d", newIdIndex);
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return "S001";
    }
}
