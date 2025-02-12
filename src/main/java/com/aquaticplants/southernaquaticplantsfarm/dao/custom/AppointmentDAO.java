package com.aquaticplants.southernaquaticplantsfarm.dao.custom;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Appointment;
import com.aquaticplants.southernaquaticplantsfarm.dao.CrudDAO;
import com.aquaticplants.southernaquaticplantsfarm.dto.AppointmentDTO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;

public interface AppointmentDAO extends CrudDAO<Appointment> {
    ArrayList<Appointment> getAppointmentDetail() throws SQLException, ClassNotFoundException;
    double calculateTotalIncome() throws SQLException, ClassNotFoundException;
    int countAppointment() throws SQLException, ClassNotFoundException;
    Map<String, Integer> getAppointmentsGroupedByDate() throws SQLException, ClassNotFoundException;
}
