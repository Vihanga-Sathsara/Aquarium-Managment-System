package com.aquaticplants.southernaquaticplantsfarm.Controller;

import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.AppointmentBO;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.CustomerBO;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.EmployeeBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.AppointmentDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.CustomerDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.EmployeeDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.AppointmentTM;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.CustomerTM;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.EmployeeTM;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextArea;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class AppointmentController implements Initializable {

    private final AppointmentBO appointmentBO = (AppointmentBO) BOFactory.getInstance().getBO(BOFactory.BOType.APPOINTMENT);
    private final EmployeeBO employeeBO = (EmployeeBO) BOFactory.getInstance().getBO(BOFactory.BOType.EMPLOYEE);
    private final CustomerBO customerBO = (CustomerBO) BOFactory.getInstance().getBO(BOFactory.BOType.CUSTOMER);

    @FXML
    private TableColumn<CustomerTM, String> COLCustomerID;

    @FXML
    private TableColumn<AppointmentTM, Double> colAmount;

    @FXML
    private TableColumn<AppointmentTM, String> colAppointmentID;

    @FXML
    private TableColumn<CustomerTM, String> colCustomerName;

    @FXML
    private TableColumn<AppointmentTM, String> colCustomerReqirement;

    @FXML
    private TableColumn<AppointmentTM, Date> colDate;

    @FXML
    private TableColumn<EmployeeTM, String> colEmployeeID;

    @FXML
    private TableColumn<EmployeeTM, String> colEmployeeName;

    @FXML
    private TableColumn<AppointmentTM, Time> colTime;

    @FXML
    private Label lblAppointmentID;

    @FXML
    private Label lblCustomerID;

    @FXML
    private Label lblEmployeeID;

    @FXML
    private JFXButton btnDelete;

    @FXML
    private JFXButton btnReset;

    @FXML
    private JFXButton btnSave;

    @FXML
    private JFXButton btnUpdate;

    @FXML
    private TableView<AppointmentTM> tblAppointment;

    @FXML
    private TableView<CustomerTM> tblCustomer;

    @FXML
    private TableView<EmployeeTM> tblEmployee;

    @FXML
    private JFXTextField txtAmount;

    @FXML
    private DatePicker txtDate;

    @FXML
    private JFXTextArea txtRequirement;

    @FXML
    private JFXTextField txtTime;

    @FXML
    void tblAppointmentOnMouseClicked(MouseEvent event) {

        AppointmentTM selectedAppointment = tblAppointment.getSelectionModel().getSelectedItem();

        if (selectedAppointment != null) {
            lblAppointmentID.setText(String.valueOf(selectedAppointment.getAppointmentID()));
            lblCustomerID.setText(String.valueOf(selectedAppointment.getCustomerID()));
            txtDate.setValue(LocalDate.parse(String.valueOf(selectedAppointment.getDate())));
            txtTime.setText(String.valueOf(selectedAppointment.getTime()));
            lblEmployeeID.setText(String.valueOf(selectedAppointment.getEmployeeID()));
            txtAmount.setText(String.valueOf(selectedAppointment.getPrice()));
            txtRequirement.setText(String.valueOf(selectedAppointment.getRequirement()));
        }

        btnDelete.setDisable(false);
        btnUpdate.setDisable(false);
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String Id = lblAppointmentID.getText();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this appointment?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> buttonType = alert.showAndWait();

        if (buttonType.get() == ButtonType.YES) {

            boolean isDeleted = appointmentBO.deleteAppointment(Id);

            if (isDeleted) {
                new Alert(Alert.AlertType.INFORMATION, "Appointment deleted...!").show();
                refreshPage();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to delete Appointment...!").show();
            }
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        refreshPage();
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
       String appointmentID = lblAppointmentID.getText();
       String customerID = lblCustomerID.getText();
       String employeeID = lblEmployeeID.getText();
       Date appointmentDate = Date.valueOf(txtDate.getValue());
        Time appointmentTime = Time.valueOf(txtTime.getText());
        Double amount = Double.valueOf(txtAmount.getText());
        String req = txtRequirement.getText();

        AppointmentDTO appointmentDTO = new AppointmentDTO(appointmentID,customerID,appointmentDate,appointmentTime,employeeID,amount,req);

        boolean isSaved = appointmentBO.saveAppointment(appointmentDTO);

        if (isSaved) {
            new Alert(Alert.AlertType.INFORMATION, "Appointment saved...!").show();
            refreshPage();
        } else {
            new Alert(Alert.AlertType.ERROR, "Fail to save Appointment...!").show();
        }

    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String appointmentID = lblAppointmentID.getText();
        String customerID = lblCustomerID.getText();
        String employeeID = lblEmployeeID.getText();
        Date appointmentDate = Date.valueOf(txtDate.getValue());
        Time appointmentTime = Time.valueOf(txtTime.getText());
        Double amount = Double.valueOf(txtAmount.getText());
        String req = txtRequirement.getText();

        AppointmentDTO appointmentDTO = new AppointmentDTO(appointmentID,customerID,appointmentDate,appointmentTime,employeeID,amount,req);

        boolean isUpdate = appointmentBO.updateAppointment(appointmentDTO);


        if (isUpdate) {
            new Alert(Alert.AlertType.INFORMATION, "Appointment updated...!").show();
            refreshPage();
        }else {
            new Alert(Alert.AlertType.ERROR, "Fail to update Appointment...!").show();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            ArrayList<EmployeeDTO> employeeDTOS = employeeBO.getEmployeeName();
            ObservableList<EmployeeTM> employeeTMS = FXCollections.observableArrayList();
            for (EmployeeDTO employeeDTO : employeeDTOS) {
                EmployeeTM employeeTM = new EmployeeTM(
                        employeeDTO.getEmployeeId(),
                        employeeDTO.getEmployeeName()
                );
                employeeTMS.add(employeeTM);

            }
            tblEmployee.setItems(employeeTMS);

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        colEmployeeName.setCellValueFactory(new PropertyValueFactory<>("employeeName"));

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

        try {
            refreshPage();
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        colAppointmentID.setCellValueFactory(new PropertyValueFactory<>("appointmentID"));
        COLCustomerID.setCellValueFactory(new PropertyValueFactory<>("customerID"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("time"));
        colEmployeeID.setCellValueFactory(new PropertyValueFactory<>("employeeID"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("price"));
        colCustomerReqirement.setCellValueFactory(new PropertyValueFactory<>("requirement"));

    }

    @FXML
    void tblCustomerOnClicked(MouseEvent event) throws SQLException, ClassNotFoundException {

        CustomerTM selectedCustomer = tblCustomer.getSelectionModel().getSelectedItem();

        if (selectedCustomer != null) {
            lblCustomerID.setText(selectedCustomer.getId());
        }
    }

    @FXML
    void tblEmployeeOnClicked(MouseEvent event) {
        EmployeeTM selectedEmployee = tblEmployee.getSelectionModel().getSelectedItem();

        if (selectedEmployee != null) {
            lblEmployeeID.setText(selectedEmployee.getEmployeeID());
        }

    }

    private void refreshTable() throws SQLException, ClassNotFoundException {
        ArrayList<AppointmentDTO> appointmentDTOS = appointmentBO.getAllAppointments();
        ObservableList<AppointmentTM> appointmentTMS = FXCollections.observableArrayList();

        for (AppointmentDTO appointmentDTO : appointmentDTOS) {
            AppointmentTM appointmentTM = new AppointmentTM(
                   appointmentDTO.getAppointmentID(),
                    appointmentDTO.getCustomerID(),
                    appointmentDTO.getDate(),
                    appointmentDTO.getTime(),
                    appointmentDTO.getEmployeeID(),
                    appointmentDTO.getPrice(),
                    appointmentDTO.getRequirement()
            );
            appointmentTMS.add(appointmentTM);

        }
        tblAppointment.setItems(appointmentTMS);
    }

    private void refreshPage() throws SQLException, ClassNotFoundException {
        refreshTable();

        String nextAppointmentID = generateNewId();
        lblAppointmentID.setText(nextAppointmentID);
        txtAmount.setText("");
        txtDate.setValue(null);
        txtRequirement.setText("");
        txtTime.setText("");
        lblEmployeeID.setText("");
        lblCustomerID.setText("");

        btnSave.setDisable(false);

        btnDelete.setDisable(true);
        btnUpdate.setDisable(true);
    }

    private String generateNewId() {
        try {

            String lastId = appointmentBO.getNextAppointmentID();
            if (lastId != null) {
                String substring = lastId.substring(2);
                int i = Integer.parseInt(substring);
                int newIdIndex = i + 1;
                return String.format("A%03d", newIdIndex);
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return "A001";
    }

}
