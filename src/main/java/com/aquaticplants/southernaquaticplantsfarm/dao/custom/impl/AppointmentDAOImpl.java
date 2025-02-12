package com.aquaticplants.southernaquaticplantsfarm.dao.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Appointment;
import com.aquaticplants.southernaquaticplantsfarm.dao.SQLUtil;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.AppointmentDAO;
import com.aquaticplants.southernaquaticplantsfarm.dto.AppointmentDTO;
import com.aquaticplants.southernaquaticplantsfarm.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class AppointmentDAOImpl implements AppointmentDAO {
    @Override
    public ArrayList<Appointment> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT * FROM appointment");

        ArrayList<Appointment> appointments = new ArrayList<>();

        while (rst.next()) {
            Appointment appointment = new Appointment(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getDate(3),
                    rst.getTime(4),
                    rst.getString(5),
                    rst.getDouble(6),
                    rst.getString(7)
            );
            appointments.add(appointment);
        }
        return appointments;
    }

    @Override
    public boolean save(Appointment appointment) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("INSERT INTO appointment VALUES (?,?,?,?,?,?,?)",
                appointment.getAppointmentID(),
                appointment.getCustomerID(),
                appointment.getDate(),
                appointment.getTime(),
                appointment.getEmployeeID(),
                appointment.getPrice(),
                appointment.getRequirement()
        );
    }

    @Override
    public boolean update(Appointment appointment) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute(
                "UPDATE appointment SET customerID = ?,date = ?,time = ?,employeeID = ?,amount = ?,requirement = ? WHERE appointmentId = ?",

                appointment.getCustomerID(),
                appointment.getDate(),
                appointment.getTime(),
                appointment.getEmployeeID(),
                appointment.getPrice(),
                appointment.getRequirement(),
                appointment.getAppointmentID()
        );
    }

    @Override
    public boolean delete(String appointmentID) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("DELETE FROM appointment WHERE appointmentId=?",appointmentID);
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT AppointmentId FROM Appointment ORDER BY AppointmentId DESC LIMIT 1");

        if(rst.next()){
            return rst.getString(1);
        }
        return null;
    }

    @Override
    public ArrayList<Appointment> getAppointmentDetail() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT * FROM appointment");

        ArrayList<Appointment> appointments = new ArrayList<>();

        while (rst.next()) {
            Appointment appointment = new Appointment(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getDate(3),
                    rst.getTime(4),
                    rst.getString(5),
                    rst.getDouble(6),
                    rst.getString(7)

            );
            appointments.add(appointment);
        }
        return appointments;
    }

    @Override
    public double calculateTotalIncome() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT SUM(amount) AS total_income FROM appointment");

        if (rst.next()) {
            return rst.getDouble("total_income"); // Retrieve the total income from the result set
        }
        return 0.0;
    }

    @Override
    public int countAppointment() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.execute("SELECT COUNT(*) AS total_appointment FROM appointment");

        if (rst.next()) {
            return rst.getInt("total_appointment");
        }
        return 0;
    }

    @Override
    public Map<String, Integer> getAppointmentsGroupedByDate() throws SQLException, ClassNotFoundException {
        String query = "SELECT DATE(date) AS appointment_date, COUNT(*) AS appointment_count FROM appointment GROUP BY DATE(date) ORDER BY DATE(date)";

        ResultSet rst = SQLUtil.execute(query);
        Map<String, Integer> appointmentData = new LinkedHashMap<>();

        while (rst.next()) {
            String date = rst.getString("appointment_date");
            int count = rst.getInt("appointment_count");
            appointmentData.put(date, count);
        }

        return appointmentData;
    }
}
