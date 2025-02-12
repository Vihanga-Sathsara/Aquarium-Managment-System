package com.aquaticplants.southernaquaticplantsfarm.Controller;

import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.ProductBO;
import com.aquaticplants.southernaquaticplantsfarm.dto.ProductsFormDTO;
import com.aquaticplants.southernaquaticplantsfarm.dto.TM.ProductsFormTM;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import com.jfoenix.controls.JFXToggleButton;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class ProductsFormController implements Initializable {

    private final ProductBO productBO = (ProductBO) BOFactory.getInstance().getBO(BOFactory.BOType.PRODUCT);

    @FXML
    private JFXButton btnDelete;

    @FXML
    private JFXButton btnReset;

    @FXML
    private JFXButton btnSave;

    @FXML
    private JFXButton btnUpdate;

    @FXML
    private ComboBox<String> cmbProductType;

    @FXML
    private TableColumn<ProductsFormTM, Double> colBuyPrice;

    @FXML
    private TableColumn<ProductsFormTM, String> colProductID;

    @FXML
    private TableColumn<ProductsFormTM, String> colProductName;

    @FXML
    private TableColumn<ProductsFormTM, Integer> colProductQuantity;

    @FXML
    private TableColumn<ProductsFormTM, String> colProductType;

    @FXML
    private TableColumn<ProductsFormTM, Double> colSellPrice;

    @FXML
    private TableColumn<ProductsFormTM, String> colSupplier;

    @FXML
    private Label lblProductID;

    @FXML
    private JFXToggleButton tglhasSupplier;


    @FXML
    private TableView<ProductsFormTM> tblProducts;

    @FXML
    private JFXTextField txtBuyPrice;

    @FXML
    private JFXTextField txtProductName;

    @FXML
    private JFXTextField txtProductQuantity;

    @FXML
    private Label lblBuyPrice;

    @FXML
    private Label lblSupplier;



    @FXML
    private JFXTextField txtSellPrice;

    @FXML
    private JFXTextField txtSupplier;


    @FXML
    void btnDeleteOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String productID = lblProductID.getText();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this product?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> buttonType = alert.showAndWait();
        if (buttonType.get() == ButtonType.YES) {

            boolean isDeleted = productBO.deleteProduct(productID);

            if (isDeleted) {
                new Alert(Alert.AlertType.INFORMATION, "Product deleted...!").show();
                refreshPage();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to delete product...!").show();
            }
        }

    }

    @FXML
    void btnResetOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        refreshPage();
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {

        String productID = lblProductID.getText();
        String productName = txtProductName.getText();
        String productType = cmbProductType.getValue();
        int productQuantity = Integer.parseInt(txtProductQuantity.getText());
        double sellPrice = Double.parseDouble(txtSellPrice.getText());
        double buyPrice;
        String supplier;

        if (tglhasSupplier.isSelected()) {
            buyPrice = Double.parseDouble(txtBuyPrice.getText());
            supplier = txtSupplier.getText();
        } else {
            buyPrice = 0.0;
            supplier = null;
        }

           ProductsFormDTO productsFormDTO = new ProductsFormDTO(productID, productName, productType, productQuantity,buyPrice,sellPrice,supplier);

            boolean isSaved = productBO.saveProduct(productsFormDTO);

            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Product saved...!").show();
                refreshPage();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to save Product...!").show();
            }

    }

    @FXML
    void btnUpdateOnUpdate(ActionEvent event) throws SQLException, ClassNotFoundException {
        String productID = lblProductID.getText();
        String productName = txtProductName.getText();
        String productType = cmbProductType.getValue();
        int productQuantity = Integer.parseInt(txtProductQuantity.getText());
        double sellPrice = Double.parseDouble(txtSellPrice.getText());
        double buyPrice = Double.parseDouble(txtBuyPrice.getText());
        String supplier = txtSupplier.getText();

        ProductsFormDTO productsFormDTO = new ProductsFormDTO(productID, productName, productType, productQuantity,buyPrice,sellPrice,supplier);

        boolean isUpdate = productBO.updateProduct(productsFormDTO);

        if (isUpdate) {
            new Alert(Alert.AlertType.INFORMATION, "Product updated...!").show();
            refreshPage();
        }else {
            new Alert(Alert.AlertType.ERROR, "Fail to update Product...!").show();
        }

    }

    @FXML
    void OnclickedProductTable(MouseEvent event) {
        ProductsFormTM selectedProduct = tblProducts.getSelectionModel().getSelectedItem();

        if (selectedProduct != null) {

                if(selectedProduct.getSupplier() != null){
                    tglhasSupplier.setSelected(true);
                }else{
                    tglhasSupplier.setSelected(false);
                }


                lblBuyPrice.setVisible(true);
                txtBuyPrice.setVisible(true);
                lblSupplier.setVisible(true);
                txtSupplier.setVisible(true);

            lblProductID.setText(selectedProduct.getProductID());
            txtProductName.setText(selectedProduct.getProductName());
            cmbProductType.setValue(selectedProduct.getProductType());
            txtProductQuantity.setText(String.valueOf(selectedProduct.getQuantity()));
            txtBuyPrice.setText(String.valueOf(selectedProduct.getBuyPrice()));
            txtSellPrice.setText(String.valueOf(selectedProduct.getSellPrice()));
            txtSupplier.setText(selectedProduct.getSupplier());


            btnSave.setDisable(true);
            btnDelete.setDisable(false);
            btnUpdate.setDisable(false);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        colProductID.setCellValueFactory(new PropertyValueFactory<>("productID"));
        colProductName.setCellValueFactory(new PropertyValueFactory<>("productName"));
        colProductType.setCellValueFactory(new PropertyValueFactory<>("productType"));
        ObservableList<String> productTypes = FXCollections.observableArrayList("Plants", "Accessories");
        cmbProductType.setItems(productTypes);
        colProductQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colBuyPrice.setCellValueFactory(new PropertyValueFactory<>("buyPrice"));
        colSellPrice.setCellValueFactory(new PropertyValueFactory<>("sellPrice"));
        colSupplier.setCellValueFactory(new PropertyValueFactory<>("supplier"));

        try {
            refreshPage();
        }  catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    private void refreshTable() throws SQLException, ClassNotFoundException {

        ArrayList<ProductsFormDTO> productsFormDTOS = productBO.getAllProducts();
        ObservableList<ProductsFormTM> productsFormTMS = FXCollections.observableArrayList();

        for (ProductsFormDTO productsFormDTO : productsFormDTOS) {
            ProductsFormTM productsFormTM = new ProductsFormTM(
                    productsFormDTO.getProductID(),
                    productsFormDTO.getProductName(),
                    productsFormDTO.getProductType(),
                    productsFormDTO.getQuantity(),
                    productsFormDTO.getBuyPrice(),
                    productsFormDTO.getSellPrice(),
                    productsFormDTO.getSupplier()
            );
            productsFormTMS.add(productsFormTM);
        }
            tblProducts.setItems(productsFormTMS);
    }

    private String generateNewId() {
        try {

            String lastId = productBO.getNewProductID();
            if (lastId != null) {
                String substring = lastId.substring(1);
                int i = Integer.parseInt(substring);
                int newIdIndex = i + 1;
                return String.format("P%03d", newIdIndex);
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return "P001";
    }

    private void refreshPage() throws SQLException, ClassNotFoundException {
        refreshTable();

        String nextProductID = generateNewId();
        lblProductID.setText(nextProductID);
        txtProductName.setText("");
        cmbProductType.setValue(null);
        txtProductQuantity.setText("");
        txtBuyPrice.setText("");
        txtSellPrice.setText("");
        txtSupplier.setText("");
        tglhasSupplier.setSelected(false);

        lblBuyPrice.setVisible(false);
        txtBuyPrice.setVisible(false);
        lblSupplier.setVisible(false);
        txtSupplier.setVisible(false);

        btnSave.setDisable(false);
        btnDelete.setDisable(true);
        btnUpdate.setDisable(true);
    }

    @FXML
    void tglhasSupplierOnAction(ActionEvent event) {
        if(tglhasSupplier.isSelected()) {
            lblBuyPrice.setVisible(true);
            txtBuyPrice.setVisible(true);
            lblSupplier.setVisible(true);
            txtSupplier.setVisible(true);
        }else {
            lblBuyPrice.setVisible(false);
            txtBuyPrice.setVisible(false);
            lblSupplier.setVisible(false);
            txtSupplier.setVisible(false);
        }
    }

}
