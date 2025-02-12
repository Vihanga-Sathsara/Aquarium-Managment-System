package com.aquaticplants.southernaquaticplantsfarm.bo.custom.impl;

import com.aquaticplants.southernaquaticplantsfarm.Entity.Customer;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.CustomerBO;
import com.aquaticplants.southernaquaticplantsfarm.dao.DAOFactory;
import com.aquaticplants.southernaquaticplantsfarm.dao.custom.CustomerDAO;
import com.aquaticplants.southernaquaticplantsfarm.dto.CustomerDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerBOImpl implements CustomerBO {

    private final CustomerDAO customerDAO = (CustomerDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOType.CUSTOMER);

    @Override
    public ArrayList<CustomerDTO> getAllCustomers() throws SQLException, ClassNotFoundException {
        ArrayList<Customer> customers = customerDAO.getAll();

        ArrayList<CustomerDTO> customerDTOs = new ArrayList<>();

        for (Customer customer : customers) {
            CustomerDTO customerDTO = new CustomerDTO();
            customerDTO.setId(customer.getId());
            customerDTO.setName(customer.getName());
            customerDTO.setAddress(customer.getAddress());
            customerDTO.setContact(customer.getContact());
            customerDTO.setGmail(customer.getGmail());

            customerDTOs.add(customerDTO);
        }
        return customerDTOs;
    }

    @Override
    public boolean saveCustomer(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException {
        Customer customer = new Customer(customerDTO.getId(), customerDTO.getName(), customerDTO.getAddress(), customerDTO.getContact(), customerDTO.getGmail());
        return customerDAO.save(customer);
    }

    @Override
    public boolean deleteCustomer(String customerID) throws SQLException, ClassNotFoundException {
        return customerDAO.delete(customerID);
    }

    @Override
    public boolean updateCustomer(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException {
        Customer customer = new Customer(customerDTO.getId(), customerDTO.getName(), customerDTO.getAddress(), customerDTO.getContact(), customerDTO.getGmail());
        return customerDAO.update(customer);
    }

    @Override
    public String getNewCustomerID() throws SQLException, ClassNotFoundException {
       return customerDAO.generateNewId();
    }

    @Override
    public ArrayList<CustomerDTO> getCustomerName() throws SQLException, ClassNotFoundException {
       ArrayList<Customer> customers = customerDAO.getCustomerName();
       ArrayList<CustomerDTO> customerDTOs = new ArrayList<>();
       for (Customer customer : customers) {
           CustomerDTO customerDTO = new CustomerDTO();
           customerDTO.setName(customer.getName());
           customerDTO.setId(customer.getId());
           customerDTOs.add(customerDTO);
       }
       return customerDTOs;
    }
}
