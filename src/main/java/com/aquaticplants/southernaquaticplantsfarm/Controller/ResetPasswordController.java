package com.aquaticplants.southernaquaticplantsfarm.Controller;

import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.UserBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.UserDTO;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class ResetPasswordController implements Initializable {

    UserBO userBO = (UserBO)BOFactory.getInstance().getBO(BOFactory.BOType.USER);

    @FXML
    private JFXButton btnConfirm;

    @FXML
    private JFXButton btnVerify;

    @FXML
    private JFXTextField txtConfirmNewPassowrd;

    @FXML
    private JFXTextField txtNewPassowrd;

    @FXML
    private JFXTextField txtOTP;

    static int gotOtp;

    @FXML
    private Label lblVerify;


    static String usergmail = "";

    public void getUserGmail(String gmail) {
        usergmail = gmail;
    }

    @FXML
    void btnConfirmOnAction(ActionEvent event) throws SQLException, ClassNotFoundException, IOException {
        String newPassword = txtNewPassowrd.getText();
        String confirmPassword = txtConfirmNewPassowrd.getText();


        if (newPassword.equals(confirmPassword)) {

            UserDTO userDTO = new UserDTO(newPassword,usergmail);

            boolean isUpdate = userBO.updatePassword(userDTO);
            if (isUpdate) {
               Alert alert =  new Alert(Alert.AlertType.INFORMATION, "Password Change Successfully...!",ButtonType.OK);
               Optional<ButtonType> buttonType = alert.showAndWait();

                if (buttonType.get() == ButtonType.OK) {
                    Stage currentStage = (Stage) btnConfirm.getScene().getWindow();
                    currentStage.close();
                    Parent load = FXMLLoader.load(getClass().getResource("/View/LoginForm.fxml"));
                    Scene scene = new Scene(load);
                    Stage stage = new Stage();
                    stage.setScene(scene);
                    stage.show();
                }

            }else {
                new Alert(Alert.AlertType.ERROR, "Fail to change Password...!").show();
            }

        }else {
            new Alert(Alert.AlertType.INFORMATION, "New Password Not Equal To Confirm Password...!").show();

        }
    }

    public void gotOtp(int code){
        gotOtp = code;
    }

    @FXML
    void btnVerifyOnAction(ActionEvent event) {

        int inputOTP = Integer.parseInt(txtOTP.getText());

        if(inputOTP == gotOtp){
            txtNewPassowrd.setVisible(true);
            txtConfirmNewPassowrd.setVisible(true);
            btnConfirm.setVisible(true);
            txtOTP.setVisible(false);
            btnVerify.setVisible(false);
            lblVerify.setText("Reset Password");
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        txtNewPassowrd.setVisible(false);
        txtConfirmNewPassowrd.setVisible(false);
        btnConfirm.setVisible(false);
    }

}
