package com.aquaticplants.southernaquaticplantsfarm.Controller;

import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.ProductBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.ProductsFormTM;
import com.jfoenix.controls.JFXButton;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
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
import javafx.event.ActionEvent;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class AdminDashboardController implements Initializable {

    public ProductBO productBO = (ProductBO) BOFactory.getInstance().getBO(BOFactory.BOType.PRODUCT);

    @FXML
    private JFXButton btnEmployee;

    @FXML
    private JFXButton btnProducts;

    @FXML
    private Button btnLogout;

    @FXML
    private Pane loadingPane;

    @FXML
    private Pane navigationPane;

    @FXML
    private Label lblTimeAndDate;

    @FXML
    private JFXButton btnBillingSystem;

    @FXML
    private JFXButton btnAppointment;

    @FXML
    private JFXButton btnReport;

    @FXML
    private Button btnNotification;

    @FXML
    void btnNotificationOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {

            ArrayList<ProductsFormTM> productsFormTMS = productBO.checkLowQuantity();

            if (!productsFormTMS.isEmpty()) {
            btnNotification.setVisible(true);
            for (ProductsFormTM productsFormTM : productsFormTMS) {
                new Alert(Alert.AlertType.INFORMATION, "Low stock alert for Product ID: " + productsFormTM.getProductID() + ", Name: " + productsFormTM.getProductName() + ", Quantity: " + productsFormTM.getQuantity()).show();
            }

        } else {
           btnNotification.setVisible(false);
        }

    }

    @FXML
    private JFXButton btnOrders;

    @FXML
    void btnOrdersOnAction(ActionEvent event) {
        navigateTo("/View/OrdersData.fxml");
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
    void btnProductsOnAction(ActionEvent event) {
        navigateTo("/View/ProductsForm.fxml");
    }

    public void navigateTo(String fxmlPath) {

        btnNotification.setVisible(false);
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
        navigateTo("/View/Portfolio.fxml");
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

        //Using thread

//        Thread clockThread = new Thread(() -> {
//            while (true) {
//                // Get the current date and time
//                LocalDateTime currentDateTime = LocalDateTime.now();
//
//                // Format the date and time
//                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//                String formattedDateTime = currentDateTime.format(formatter);
//
//                // Update the label on the JavaFX Application Thread
//                Platform.runLater(() -> lblTimeAndDate.setText(formattedDateTime));
//
//                // Sleep for 1 second before updating again
//                try {
//                    Thread.sleep(1000);
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                }
//            }
//        });
//
//        // Set the thread as a daemon so it doesn't block the application from closing
//        clockThread.setDaemon(true);
//        clockThread.start();
    }

    @FXML
    private JFXButton btnAddUser;

    @FXML
    void btnAddUserOnAction(ActionEvent event) {
        navigateTo("/View/AddUsers.fxml");
    }

    @FXML
    private JFXButton btnCustomer;

    @FXML
    void btnCustomerOnAction(ActionEvent event) {
        navigateTo("/View/Customer.fxml");
    }

    @FXML
    void btnSupplierOnAction(ActionEvent event) {
        navigateTo("/View/Supplier.fxml");
    }


}
