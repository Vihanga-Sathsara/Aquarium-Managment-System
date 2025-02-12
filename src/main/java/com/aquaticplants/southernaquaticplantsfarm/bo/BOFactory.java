package com.aquaticplants.southernaquaticplantsfarm.bo;

import com.aquaticplants.southernaquaticplantsfarm.bo.custom.impl.*;


public class BOFactory {
    private static BOFactory bofactory;

    private BOFactory() {}

    public static BOFactory getInstance() {
       return bofactory == null ? bofactory = new BOFactory() : bofactory;
    }

    public enum BOType {
        PRODUCT, SUPPLIER, CUSTOMER,EMPLOYEE,APPOINTMENT,USER,ORDER,ORDERDETAIL
    }

    public SuperBO getBO(BOType type) {
        switch (type) {

            case PRODUCT:
                return new ProductBOImpl();
            case SUPPLIER:
                return new SupplierBOImpl();
            case CUSTOMER:
                return new CustomerBOImpl();
            case EMPLOYEE:
                return new EmployeeBOImpl();
            case APPOINTMENT:
                return new AppointmentBOImpl();
            case USER:
                return new UserBOImpl();
            case ORDER:
                return new OrderBOImpl();
            default:
                return null;
        }
    }
}
