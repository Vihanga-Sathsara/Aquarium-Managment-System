package com.aquaticplants.southernaquaticplantsfarm.Controller;

import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.EmployeeBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.EmployeeDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.EmployeeTM;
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

public class EmployeeController implements Initializable {

    private final EmployeeBO employeeBO = (EmployeeBO) BOFactory.getInstance().getBO(BOFactory.BOType.EMPLOYEE);

    @FXML
    private JFXButton btnDelete;

    @FXML
    private JFXButton btnReset;

    @FXML
    private JFXButton btnSave;

    @FXML
    private JFXButton btnUpdate;

    @FXML
    private TableColumn<EmployeeTM, String> colEmployeeID;

    @FXML
    private TableColumn<EmployeeTM, String> colEmployeeName;

    @FXML
    private TableColumn<EmployeeTM, String> colEmployeeAddress;

    @FXML
    private TableColumn<EmployeeTM, Integer> colEmployeeContact;

    @FXML
    private TableColumn<EmployeeTM, String> colEmployeeGmail;


    @FXML
    private TableView<EmployeeTM> tblEmployee;

    @FXML
    private JFXTextField txtEmployeeAddress;

    @FXML
    private JFXTextField txtEmployeeContact;

    @FXML
    private JFXTextField txtEmployeeGmail;

    @FXML
    private Label lblEmployeeID;

    @FXML
    private JFXTextField txtEmployeeName;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colEmployeeID.setCellValueFactory(new PropertyValueFactory<>("employeeID"));
        colEmployeeName.setCellValueFactory(new PropertyValueFactory<>("employeeName"));
        colEmployeeAddress.setCellValueFactory(new PropertyValueFactory<>("employeeAddress"));
        colEmployeeContact.setCellValueFactory(new PropertyValueFactory<>("employeeContact"));
        colEmployeeGmail.setCellValueFactory(new PropertyValueFactory<>("employeeGmail"));

        try {
            refreshPage();
        }  catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String employeeId = lblEmployeeID.getText();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this employee?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> buttonType = alert.showAndWait();

        if (buttonType.get() == ButtonType.YES) {

            boolean isDeleted = employeeBO.deleteEmployees(employeeId);

            if (isDeleted) {
                new Alert(Alert.AlertType.INFORMATION, "Employee deleted...!").show();
                refreshPage();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to delete Employee...!").show();
            }
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        refreshPage();
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String employeeID = lblEmployeeID.getText();
        String employeeName = txtEmployeeName.getText();
        String employeeAddress = txtEmployeeAddress.getText();
        String employeeContact = txtEmployeeContact.getText();
        String employeeGmail = txtEmployeeGmail.getText();

        String nameandaddressPattern = "^[A-Za-z ]+$";
        String emailPattern = "^[\\w!#$%&'*+/=?`{|}~^-]+(?:\\.[\\w!#$%&'*+/=?`{|}~^-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,6}$";
        String phonePattern = "^(\\d+)||((\\d+\\.)(\\d){2})$";

        boolean isValidEmployeeName = employeeName.matches(nameandaddressPattern);
        boolean isValidEmployeeAddress = employeeAddress.matches(nameandaddressPattern);
        boolean isValidEmployeeContact = employeeContact.matches(phonePattern);
        boolean isValidEmployeeGmail = employeeGmail.matches(emailPattern);


        if (isValidEmployeeName && isValidEmployeeAddress && isValidEmployeeContact && isValidEmployeeGmail) {
            EmployeeDTO employeeDTO = new EmployeeDTO(employeeID, employeeName, employeeAddress, employeeContact, employeeGmail);

            boolean isSaved = employeeBO.saveEmployees(employeeDTO);

            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Employee saved...!").show();
                refreshPage();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to save Employee...!").show();
            }

        }
    }

    @FXML
    void txtEmployeeAddressOnKeyTyped(KeyEvent event) {
        String nameAndAddressPattern = "^[A-Za-z ]+$";
        if (txtEmployeeAddress.getText().matches(nameAndAddressPattern)) {
            txtEmployeeAddress.setStyle(txtEmployeeAddress.getStyle() + "-jfx-focus-color: #7367F0;");
        }else{
            txtEmployeeAddress.setStyle(txtEmployeeAddress.getStyle() + "-jfx-focus-color: red;");
        }

    }

    @FXML
    void txtEmployeeContactOnKeyTyped(KeyEvent event) {
        String phonePattern = "^(\\d+)||((\\d+\\.)(\\d){2})$";
        if (txtEmployeeContact.getText().matches(phonePattern)) {
            txtEmployeeContact.setStyle(txtEmployeeContact.getStyle() + "-jfx-focus-color: #7367F0;");
        }else{
            txtEmployeeContact.setStyle(txtEmployeeContact.getStyle() + "-jfx-focus-color: red;");
        }
    }

    @FXML
    void txtEmployeeGmailOnKeyTyped(KeyEvent event) {
        String emailPattern = "^[\\w!#$%&'*+/=?`{|}~^-]+(?:\\.[\\w!#$%&'*+/=?`{|}~^-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,6}$";
        if (txtEmployeeGmail.getText().matches(emailPattern)) {
            txtEmployeeGmail.setStyle(txtEmployeeGmail.getStyle() + "-jfx-focus-color: #7367F0;");
        }else{
            txtEmployeeGmail.setStyle(txtEmployeeGmail.getStyle() + "-jfx-focus-color: red;");
        }
    }

    @FXML
    void txtEmployeeNameOnKeyTyped(KeyEvent event) {
        String nameAndAddressPattern = "^[A-Za-z ]+$";
        if (txtEmployeeName.getText().matches(nameAndAddressPattern)) {
            txtEmployeeName.setStyle(txtEmployeeName.getStyle() + "-jfx-focus-color: #7367F0;");
        }else{
            txtEmployeeName.setStyle(txtEmployeeName.getStyle() + "-jfx-focus-color: red;");
        }
    }


    @FXML
    void OnclickedEmployeeTable(MouseEvent event) {
        EmployeeTM selectedEmployee = tblEmployee.getSelectionModel().getSelectedItem();

        if (selectedEmployee != null) {
            lblEmployeeID.setText(selectedEmployee.getEmployeeID());
            txtEmployeeName.setText(selectedEmployee.getEmployeeName());
            txtEmployeeAddress.setText(selectedEmployee.getEmployeeAddress());
            txtEmployeeContact.setText(selectedEmployee.getEmployeeContact());
            txtEmployeeGmail.setText(selectedEmployee.getEmployeeGmail());

            btnDelete.setDisable(false);
            btnUpdate.setDisable(false);
        }
    }

    private void resetStyle(){
        txtEmployeeName.setStyle("");
        txtEmployeeAddress.setStyle("");
        txtEmployeeContact.setStyle("");
        txtEmployeeGmail.setStyle("");
    }

    @FXML
    void btnUpdateOnUpdate(ActionEvent event) throws SQLException, ClassNotFoundException {

        String employeeID = lblEmployeeID.getText();
        String employeeName = txtEmployeeName.getText();
        String employeeAddress = txtEmployeeAddress.getText();
        String employeeContact = txtEmployeeContact.getText();
        String employeeGmail = txtEmployeeGmail.getText();

        EmployeeDTO employeeDTO = new EmployeeDTO(employeeID, employeeName, employeeAddress, employeeContact, employeeGmail);

        boolean isUpdate = employeeBO.updateEmployees(employeeDTO);

        if (isUpdate) {
            new Alert(Alert.AlertType.INFORMATION, "Employee updated...!").show();
            refreshPage();
        }else {
            new Alert(Alert.AlertType.ERROR, "Fail to update Employee...!").show();
        }

    }

    private String generateNewID(){

        try {
            String lastId = employeeBO.getNextEmployeeID();

            if (lastId != null) {
                String substring = lastId.substring(1);
                int i = Integer.parseInt(substring);
                int newIdIndex = i + 1;
                return String.format("E%03d", newIdIndex);
            }
        }catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return "E001";
    }

    private void refreshTable() throws SQLException, ClassNotFoundException {
        ArrayList<EmployeeDTO>  employeeDTOS = employeeBO.getAllEmployees();
        ObservableList<EmployeeTM> employeeTMS = FXCollections.observableArrayList();

        for (EmployeeDTO employeeDT0 : employeeDTOS) {
            EmployeeTM employeeTM = new EmployeeTM(
                    employeeDT0.getEmployeeId(),
                    employeeDT0.getEmployeeName(),
                    employeeDT0.getEmployeeAddress(),
                    employeeDT0.getEmployeeContact(),
                    employeeDT0.getEmployeeGmail()
            );

            employeeTMS.add(employeeTM);
        }
        tblEmployee.setItems(employeeTMS);
    }

    private void refreshPage() throws SQLException, ClassNotFoundException {
        refreshTable();
        resetStyle();

        String nextEmployeeID = generateNewID();
        lblEmployeeID.setText(nextEmployeeID);
        txtEmployeeName.setText("");
        txtEmployeeAddress.setText("");
        txtEmployeeContact.setText("");
        txtEmployeeGmail.setText("");

        btnSave.setDisable(false);

        btnDelete.setDisable(true);
        btnUpdate.setDisable(true);
    }

}
