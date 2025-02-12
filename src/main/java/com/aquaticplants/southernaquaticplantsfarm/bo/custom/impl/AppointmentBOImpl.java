package com.aquaticplants.southernaquaticplantsfarm.bo.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Appointment;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.AppointmentBO;
import com.aquaticplants.southernaquaticplantsfarm.dao.DAOFactory;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.AppointmentDAO;
import com.aquaticplants.southernaquaticplantsfarm.dto.AppointmentDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;


public class AppointmentBOImpl implements AppointmentBO {
    AppointmentDAO appointmentDAO = (AppointmentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOType.APPOINTMENT);

    @Override
    public String getNextAppointmentID() throws SQLException, ClassNotFoundException {
        return appointmentDAO.generateNewId();
    }

    @Override
    public boolean saveAppointment(AppointmentDTO appointmentDTO) throws SQLException, ClassNotFoundException {
        Appointment appointment = new Appointment(appointmentDTO.getAppointmentID(),
                appointmentDTO.getCustomerID(),
                appointmentDTO.getDate(),
                appointmentDTO.getTime(),
                appointmentDTO.getEmployeeID(),
                appointmentDTO.getPrice(),
                appointmentDTO.getRequirement()
        );
        return appointmentDAO.save(appointment);
    }

    @Override
    public boolean updateAppointment(AppointmentDTO appointmentDTO) throws SQLException, ClassNotFoundException {
       Appointment appointment = new Appointment(appointmentDTO.getAppointmentID(),appointmentDTO.getCustomerID(),appointmentDTO.getDate(),appointmentDTO.getTime(),appointmentDTO.getEmployeeID(),appointmentDTO.getPrice(),appointmentDTO.getRequirement());
       return appointmentDAO.update(appointment);
    }

    @Override
    public boolean deleteAppointment(String appointmentID) throws SQLException, ClassNotFoundException {
        return appointmentDAO.delete(appointmentID);
    }

    @Override
    public ArrayList<AppointmentDTO> getAllAppointments() throws SQLException, ClassNotFoundException {
       ArrayList<Appointment> appointments = appointmentDAO.getAll();
       ArrayList<AppointmentDTO> appointmentDTOs = new ArrayList<>();

       for (Appointment appointment : appointments) {
           appointmentDTOs.add(new AppointmentDTO(
                   appointment.getAppointmentID(),
                   appointment.getCustomerID(),
                   appointment.getDate(),
                   appointment.getTime(),
                   appointment.getEmployeeID(),
                   appointment.getPrice(),
                   appointment.getRequirement()
           ));
       }
       return appointmentDTOs;
    }

    @Override
    public ArrayList<AppointmentDTO> getAppointmentDetail() throws SQLException, ClassNotFoundException {
        ArrayList<Appointment> appointments = appointmentDAO.getAppointmentDetail();
        ArrayList<AppointmentDTO> appointmentDTOs = new ArrayList<>();

        for (Appointment appointment : appointments) {
            appointmentDTOs.add(new AppointmentDTO(
                    appointment.getAppointmentID(),
                    appointment.getCustomerID(),
                    appointment.getDate(),
                    appointment.getTime(),
                    appointment.getEmployeeID(),
                    appointment.getPrice(),
                    appointment.getRequirement()
            ));
        }
        return appointmentDTOs;

    }

    @Override
    public double calculateTotalIncome() throws SQLException, ClassNotFoundException {
        return appointmentDAO.calculateTotalIncome();
    }

    @Override
    public int countAppointment() throws SQLException, ClassNotFoundException {
        return appointmentDAO.countAppointment();
    }

    @Override
    public Map<String, Integer> getAppointmentsGroupedByDate() throws SQLException, ClassNotFoundException {
       return appointmentDAO.getAppointmentsGroupedByDate();
    }
}
