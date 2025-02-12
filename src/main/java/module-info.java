module com.aquaticplants.southernaquaticplantsfarm {
    requires javafx.fxml;
    requires java.sql;
    requires lombok;
    requires com.jfoenix;
    requires javafx.controls;
    requires mysql.connector.j;
    requires java.mail;
    requires net.sf.jasperreports.core;
    requires org.apache.poi.poi;


    opens com.aquaticplants.southernaquaticplantsfarm.dto to javafx.base;
    opens com.aquaticplants.southernaquaticplantsfarm.dto.TM to javafx.base;
    opens com.aquaticplants.southernaquaticplantsfarm.Controller to javafx.fxml;
    exports com.aquaticplants.southernaquaticplantsfarm;
    exports com.aquaticplants.southernaquaticplantsfarm.dao;
    exports com.aquaticplants.southernaquaticplantsfarm.Entity;
}