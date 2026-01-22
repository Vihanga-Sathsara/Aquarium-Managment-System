package com.aquaticplants.southernaquaticplantsfarm.dao;

import com.aquaticplants.southernaquaticplantsfarm.dao.custom.impl.*;

public class DAOFactory {
    private static DAOFactory daoFactory;

    private DAOFactory() {}

    public static DAOFactory getInstance() {
        return daoFactory == null ? daoFactory = new DAOFactory() : daoFactory;
    }

    public enum DAOType {
        PRODUCT,CUSTOMER,SUPPLIER,EMPLOYEE,APPOINTMENT,USER,ORDER,ORDERDETAIL,PRODUCTDETAIL
    }

    public SuperDAO getDAO(DAOType daoType) {
        switch (daoType) {
                case PRODUCT:
                    return new ProductFormDAOImpl();
                case CUSTOMER:
                    return new CustomerDAOImpl();
                case SUPPLIER:
                    return new SupplierDAOImpl();
                case EMPLOYEE:
                     return new EmployeeDAOImpl();
                case APPOINTMENT:
                    return new AppointmentDAOImpl();
                case USER:
                    return new UserDAOImpl();
                case ORDER:
                    return new OrderDAOImpl();
                case ORDERDETAIL:
                    return new OrderDetailDAOImpl();
                case PRODUCTDETAIL:
                    return new ProductsDetailDAOImpl();
                default:
                    return null;
        }
    }

}
