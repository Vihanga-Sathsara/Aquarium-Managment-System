package com.aquaticplants.southernaquaticplantsfarm.bo.custom;
import com.aquaticplants.southernaquaticplantsfarm.bo.SuperBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.AppointmentDTO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;

public interface AppointmentBO extends SuperBO {
    String getNextAppointmentID() throws SQLException,ClassNotFoundException;
    boolean saveAppointment(AppointmentDTO appointmentDTO) throws SQLException, ClassNotFoundException;
    boolean updateAppointment(AppointmentDTO appointmentDTO) throws SQLException, ClassNotFoundException;
    boolean deleteAppointment(String appointmentID) throws SQLException, ClassNotFoundException;
    ArrayList<AppointmentDTO> getAllAppointments() throws SQLException, ClassNotFoundException;
    ArrayList<AppointmentDTO> getAppointmentDetail() throws SQLException, ClassNotFoundException;
    double calculateTotalIncome() throws SQLException, ClassNotFoundException;
    int countAppointment() throws SQLException, ClassNotFoundException;
    Map<String, Integer> getAppointmentsGroupedByDate() throws SQLException, ClassNotFoundException;
}
