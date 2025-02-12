package com.aquaticplants.southernaquaticplantsfarm.Controller;


import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.EmployeeBO;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.UserBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.EmployeeDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.EmployeeTM;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.UserTM;
import com.aquaticplants.southernaquaticplantsfarm.dto.UserDTO;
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


import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class UsersController implements Initializable {

    private final UserBO userBO = (UserBO) BOFactory.getInstance().getBO(BOFactory.BOType.USER);
    private final EmployeeBO employeeBO = (EmployeeBO) BOFactory.getInstance().getBO(BOFactory.BOType.EMPLOYEE);
    @FXML
    private TableColumn<UserTM, String> colUserName;

    @FXML
    private JFXButton btnDelete;

    @FXML
    private JFXButton btnReset;

    @FXML
    private JFXButton btnSave;

    @FXML
    private JFXButton btnUpdate;

    @FXML
    private ComboBox<String> cmbJobRole;

    @FXML
    private TableColumn<EmployeeTM, String> colEmployee;

    @FXML
    private TableColumn<UserTM, String> colEmployeeID;

    @FXML
    private TableColumn<UserTM, String> colGmail;

    @FXML
    private TableColumn<UserTM, String> colJobRole;

    @FXML
    private TableColumn<UserTM, String> colUserID;

    @FXML
    private TableColumn<UserTM, String> coluserPassword;

    @FXML
    private Label lblEmployeeID;

    @FXML
    private Label lblUserID;

    @FXML
    private TableView<EmployeeTM> tblEmployee;

    @FXML
    private TableColumn<EmployeeTM, String> colEmployeeId;

    @FXML
    private TableView<UserTM> tbluser;


    @FXML
    private JFXTextField txtConfirmPassword;

    @FXML
    private Label lblGmail;


    @FXML
    private JFXTextField txtPassword;

    @FXML
    private JFXTextField txtUserName;

    @FXML
    void btnDeleteOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String userID = lblUserID.getText();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this user?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> buttonType = alert.showAndWait();

        if (buttonType.get() == ButtonType.YES) {

            boolean isDeleted = userBO.deleteUser(userID);

            if (isDeleted) {
                new Alert(Alert.AlertType.INFORMATION, "User deleted...!").show();
                refreshPage();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to delete User...!").show();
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
        String userID = lblUserID.getText();
        String userName = txtUserName.getText();
        String jobRole = cmbJobRole.getValue();
        String password = txtPassword.getText();
        String confirmPassword = txtConfirmPassword.getText();
        String gmail = lblGmail.getText();

        if(txtUserName.getText().isEmpty() || txtPassword.getText().isEmpty() || txtConfirmPassword.getText().isEmpty()) {
            new Alert(Alert.AlertType.INFORMATION, "Please Fill the all details...!").show();
        }else{
            if(password.equals(confirmPassword)) {
                UserDTO userDTO = new UserDTO(userID, userName, jobRole, password, gmail, employeeID);
                boolean isSaved = userBO.saveUser(userDTO);

                if(isSaved){
                    new Alert(Alert.AlertType.INFORMATION, "User saved...!").show();
                    refreshPage();
                }else {
                    new Alert(Alert.AlertType.ERROR, "Fail to save User...!").show();
                }
            }
        }


    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {

        String userID = lblUserID.getText();
        String userName = txtUserName.getText();
        String jobRole = cmbJobRole.getValue();
        String password = txtPassword.getText();
        String gmail = lblGmail.getText();

        if(password.equals(txtConfirmPassword.getText())) {
            UserDTO userDTO = new UserDTO(userID,userName,jobRole,password,gmail);

            boolean isUpdate = userBO.updateUsers(userDTO);

            if (isUpdate) {
                new Alert(Alert.AlertType.INFORMATION, "Customer updated...!").show();
                refreshPage();
            }else {
                new Alert(Alert.AlertType.ERROR, "Fail to update Customer...!").show();
            }
        }else{
            new Alert(Alert.AlertType.INFORMATION, "Confirmed Password is not match...!").show();
        }

    }

    @FXML
    void tblEmployeeClickedOnAction(MouseEvent event) {

       EmployeeTM selectedEmployee = tblEmployee.getSelectionModel().getSelectedItem();

        if (selectedEmployee != null) {
            lblEmployeeID.setText(selectedEmployee.getEmployeeID());
            lblGmail.setText(selectedEmployee.getEmployeeGmail());
        }

    }

    @FXML
    void tbluserClickedOnAction(MouseEvent event) {

        UserTM selectedUser = tbluser.getSelectionModel().getSelectedItem();

        if (selectedUser != null) {
            lblEmployeeID.setText(selectedUser.getEmployeeID());
            lblUserID.setText(selectedUser.getUserID());
            txtUserName.setText(selectedUser.getUserName());
            cmbJobRole.setValue(selectedUser.getJobRole());
            txtPassword.setText(selectedUser.getPassword());
            txtConfirmPassword.setText(selectedUser.getPassword());
            lblGmail.setText(selectedUser.getGmail());



            tblEmployee.setVisible(false);
            btnDelete.setDisable(false);
            btnUpdate.setDisable(false);
            btnSave.setDisable(true);
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colUserID.setCellValueFactory(new PropertyValueFactory<>("userID"));
        colUserName.setCellValueFactory(new PropertyValueFactory<>("userName"));
        colJobRole.setCellValueFactory(new PropertyValueFactory<>("jobRole"));
        coluserPassword.setCellValueFactory(new PropertyValueFactory<>("password"));
        colGmail.setCellValueFactory(new PropertyValueFactory<>("gmail"));
        colEmployeeID.setCellValueFactory(new PropertyValueFactory<>("employeeID"));

        ObservableList<String> jobRoles = FXCollections.observableArrayList("Admin", "User");
        cmbJobRole.setItems(jobRoles);

        colEmployee.setCellValueFactory(new PropertyValueFactory<>("employeeName"));
        colEmployeeId.setCellValueFactory(new PropertyValueFactory<>("employeeID"));


        try {
            refreshPage();
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void refreshTable() throws SQLException, ClassNotFoundException {
        ArrayList<UserDTO> userDTOS = userBO.getAllUsers();
        ObservableList<UserTM> userTMS = FXCollections.observableArrayList();

        for (UserDTO userDT0 : userDTOS) {
           UserTM userTM = new UserTM(
                   userDT0.getUserID(),
                   userDT0.getUserName(),
                   userDT0.getJobRole(),
                   userDT0.getPassword(),
                   userDT0.getGmail(),
                   userDT0.getEmployeeID()
            );

           userTMS.add(userTM);
        }
        tbluser.setItems(userTMS);
    }

    private void refreshPage() throws SQLException, ClassNotFoundException {
          refreshTable();

          String nextUserID = generateNewID();
          lblUserID.setText(nextUserID);

            ArrayList<EmployeeDTO> EmployeeDTOS = employeeBO.getEmployeeName();
            ObservableList<EmployeeTM> EmployeeTMS = FXCollections.observableArrayList();
            for (EmployeeDTO employeeDTO : EmployeeDTOS) {
                EmployeeTM employeeTM = new EmployeeTM(
                        employeeDTO.getEmployeeName(),
                        employeeDTO.getEmployeeId(),
                        employeeDTO.getEmployeeGmail()
                );
                EmployeeTMS.add(employeeTM);
            }
            tblEmployee.setItems(EmployeeTMS);
            tblEmployee.setVisible(true);



          lblEmployeeID.setText("");
          txtUserName.setText("");
          cmbJobRole.setValue(null);
          txtPassword.setText("");
          txtConfirmPassword.setText("");
          lblGmail.setText("");

          btnSave.setDisable(false);
          btnDelete.setDisable(true);
          btnUpdate.setDisable(true);

    }

    public String generateNewID() {
        try {
            String lastId = userBO.getNewUserID();
            if (lastId != null) {
                String substring = lastId.substring(1);
                int i = Integer.parseInt(substring);
                int newIdIndex = i + 1;
                return String.format("U%03d", newIdIndex);
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return "U001";
    }
}
