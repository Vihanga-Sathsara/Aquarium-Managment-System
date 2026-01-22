package com.aquaticplants.southernaquaticplantsfarm.Controller;

import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.UserBO;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXPasswordField;
import com.jfoenix.controls.JFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginFormController implements Initializable {


    private final UserBO userBO = (UserBO) BOFactory.getInstance().getBO(BOFactory.BOType.USER);




    @FXML
    private JFXButton btnLogin;

    @FXML
    private Hyperlink hyperLinkForgotPassword;

    @FXML
    private JFXPasswordField txtPassword;

    @FXML
    private JFXTextField txtUserName;

    @FXML
    private CheckBox ckbPassword;

    @FXML
    private JFXTextField txtpassword;

    @FXML
    void btnLoginOnAction(ActionEvent event) {
        String inputUserName = txtUserName.getText();
        String inputPassword;

        if(ckbPassword.isSelected()) {
            inputPassword = txtpassword.getText();
        }else {
            inputPassword = txtPassword.getText();
        }

        try{
            String jobRole = userBO.checkLogin(inputUserName, inputPassword);

            if(jobRole.equals("Admin")){
                Stage currentStage = (Stage) btnLogin.getScene().getWindow();
                currentStage.close();
                Parent load = FXMLLoader.load(getClass().getResource("/View/AdminDashboard.fxml"));
                Scene scene = new Scene(load);
                Stage stage = new Stage();
                stage.setScene(scene);
                stage.show();
            } else if (jobRole.isEmpty()) {
                new Alert(Alert.AlertType.ERROR, "Incorrect username or password").show();
            }else {
                Stage currentStage = (Stage) btnLogin.getScene().getWindow();
                currentStage.close();
                Parent load = FXMLLoader.load(getClass().getResource("/View/UserDashboard.fxml"));
                Scene scene = new Scene(load);
                Stage stage = new Stage();
                stage.setScene(scene);
                stage.show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to load page!").show();
        }
    }

    @FXML
    void hyperLinkForgotPassword(ActionEvent event) {
        try{
            Parent load = FXMLLoader.load(getClass().getResource("/View/RecoveryCodeEmail.fxml"));
            Scene scene = new Scene(load);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();
        }catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to load page!").show();
        }

    }

    @FXML
    void ckbPasswordOnAction(ActionEvent event) {
        if(ckbPassword.isSelected()){
            txtpassword.setVisible(true);
            txtpassword.setText(txtPassword.getText());
            txtPassword.setVisible(false);
        }else{
            txtPassword.setText(txtpassword.getText());
            txtpassword.setVisible(false);
            txtPassword.setVisible(true);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        txtpassword.setVisible(false);
    }
}
