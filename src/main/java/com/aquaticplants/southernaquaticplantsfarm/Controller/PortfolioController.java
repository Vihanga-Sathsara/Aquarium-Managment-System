package com.aquaticplants.southernaquaticplantsfarm.Controller;

import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.AppointmentBO;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.OrderBO;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;

import java.net.URL;
import java.sql.SQLException;
import java.util.Map;
import java.util.ResourceBundle;

public class PortfolioController implements Initializable {


    private final OrderBO orderBO = (OrderBO) BOFactory.getInstance().getBO(BOFactory.BOType.ORDER);
    private final AppointmentBO appointmentBO = (AppointmentBO) BOFactory.getInstance().getBO(BOFactory.BOType.APPOINTMENT);


    @FXML
    private Label lblIncome;

    @FXML
    private Label lblOrderCount;

    @FXML
    private Label lblAppointmentCount;

    @FXML
    private BarChart<String, Number> barchartAppointmentCount;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            double totalOrdersIncome = orderBO.calculateTotalIncome();
            double totalAppointmetIncome = appointmentBO.calculateTotalIncome();

            lblIncome.setText(String.valueOf(totalOrdersIncome + totalAppointmetIncome));

            int orderCount = orderBO.countOrder();
            int appointmentCount = appointmentBO.countAppointment();

            lblOrderCount.setText(String.valueOf(orderCount));
            lblAppointmentCount.setText(String.valueOf(appointmentCount));

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        Map<String, Integer> appointmentData = null;
        Map<String, Integer> orderData = null;

        try {
            // Get appointments data
            appointmentData = appointmentBO.getAppointmentsGroupedByDate();
            // Create a new series for the appointment counts
            XYChart.Series<String, Number> appointmentSeries = new XYChart.Series<>();
            appointmentSeries.setName("Appointments");

            // Add appointment data to the series
            for (Map.Entry<String, Integer> entry : appointmentData.entrySet()) {
                String date = entry.getKey();         // Date
                int count = entry.getValue();         // Appointment count
                appointmentSeries.getData().add(new XYChart.Data<>(date, count));
            }

            // Get order data
            orderData = orderBO.getOrdersGroupedByDate();
            // Create a new series for the order counts
            XYChart.Series<String, Number> orderSeries = new XYChart.Series<>();
            orderSeries.setName("Orders");

            // Add order data to the series
            for (Map.Entry<String, Integer> entry : orderData.entrySet()) {
                String date = entry.getKey();         // Date
                int count = entry.getValue();         // Order count
                orderSeries.getData().add(new XYChart.Data<>(date, count));
            }

            // Add both series to the chart
            barchartAppointmentCount.getData().clear(); // Clear existing data if any
            barchartAppointmentCount.getData().addAll(appointmentSeries, orderSeries);

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
