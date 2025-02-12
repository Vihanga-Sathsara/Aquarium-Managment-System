package com.aquaticplants.southernaquaticplantsfarm.Controller;

import com.jfoenix.controls.JFXButton;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class UserDashBoardController implements Initializable {

    @FXML
    private JFXButton btnAppointment;

    @FXML
    private JFXButton btnBillingSystem;

    @FXML
    private JFXButton btnEmployee;

    @FXML
    private Button btnLogout;

    @FXML
    private JFXButton btnSupplier;

    @FXML
    private Label lblTimeAndDate;

    @FXML
    private Pane loadingPane;

    @FXML
    private Pane navigationPane;

    @FXML
    void btnAppointmentOnAction(ActionEvent event) {
        navigateTo("/View/Appointment.fxml");
    }

    @FXML
    void btnBillingSystemOnAction(ActionEvent event) {
        navigateTo("/View/BillingForm.fxml");
    }

    @FXML
    void btnEmployeeOnAction(ActionEvent event) {
        navigateTo("/View/Employee.fxml");
    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) throws IOException {
        Stage currentStage = (Stage) btnLogout.getScene().getWindow();
        currentStage.close();
        Parent load = FXMLLoader.load(getClass().getResource("/View/LoginForm.fxml"));
        Scene scene = new Scene(load);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void btnSupplierOnAction(ActionEvent event) {
        navigateTo("/View/Supplier.fxml");
    }

    public void navigateTo(String fxmlPath) {

//        btnNotification.setVisible(false);
        try {
            loadingPane.getChildren().clear();
            AnchorPane load = FXMLLoader.load(getClass().getResource(fxmlPath));
            loadingPane.getChildren().add(load);
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to load page!").show();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Timeline timeline = new Timeline(
                new KeyFrame(
                        Duration.seconds(1),
                        event -> {
                            // Get the current date and time
                            LocalDateTime currentDateTime = LocalDateTime.now();

                            // Format the date and time
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMM d, yyyy HH:mm:ss");
                            String formattedDateTime = currentDateTime.format(formatter);

                            // Update the label with the formatted date and time
                            lblTimeAndDate.setText(formattedDateTime);
                        }
                )
        );

        // Set the timeline to run indefinitely
        timeline.setCycleCount(Timeline.INDEFINITE);

        // Start the timeline
        timeline.play();

    }

}
