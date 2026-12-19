package proj;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.stage.Window;

import javax.swing.*;
import java.net.URL;
import java.util.ResourceBundle;

import static proj.Tools.*;

public class AddItemController implements Initializable {

    @FXML private TextField idField;
    @FXML private TextField itemNameField;
    @FXML private ComboBox<String> areaCombo;
    @FXML private TextField qtyField;
    @FXML private TextField buyPriceField;
    @FXML private TextField sellPriceField;
    @FXML private Button closeButton;
    @FXML private Button addButton;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setIDField();
    }

    private void setIDField() {
        int nextID = DatabaseConnection.getNextID("PRODUCT");
        idField.setText(Integer.toString(nextID));

    }

    @FXML
    protected void addItemButtonClicked(ActionEvent event) {
        if (isFieldsValidated()) {
            Product productToAdd = new Product();
            productToAdd.setProductID(Integer.parseInt(idField.getText()));
            productToAdd.setName(itemNameField.getText());
            productToAdd.setArea(areaCombo.getValue());
            productToAdd.setQty(Integer.parseInt(qtyField.getText()));
            productToAdd.setBuyPrice(Double.parseDouble(buyPriceField.getText()));
            productToAdd.setSalePrice(Double.parseDouble(sellPriceField.getText()));

            DatabaseConnection.addProductToDatabase(productToAdd);

            // Reset fields back to blank and increment the product ID
            setIDField();
            itemNameField.setText("");
            areaCombo.setValue(null);
            qtyField.setText("");
            buyPriceField.setText("");
            sellPriceField.setText("");

            // Pop up dialog so the user knows their item was added successfully
            JOptionPane.showMessageDialog(null, "Item added to database successfully", "Success!", JOptionPane.INFORMATION_MESSAGE);

            // Close window and return to the main stock management view
            closeButtonClicked(null);
        }
    }

    @FXML
    public void closeButtonClicked(ActionEvent event) {
        Stage thisStage = (Stage) closeButton.getScene().getWindow();
        thisStage.close();
    }

    private boolean isFieldsValidated() {
        boolean result;
        if (itemNameField.getText().isEmpty() || areaCombo.getSelectionModel().getSelectedItem() == null ||
        qtyField.getText().isEmpty() || buyPriceField.getText().isEmpty() || sellPriceField.getText().isEmpty()) {
            result = false;
        } else {

            // Check whether qty, buy price, and sell price are numeric
            if (isStringNumericInteger(qtyField.getText()) && isStringNumericDouble(buyPriceField.getText()) && isStringNumericDouble(sellPriceField.getText())) {
                result = true;
            } else {
                result = false;
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("Qty, Buy Price, or Sell Price are not valid");
                alert.show();
            }

        }
        return result;
    }



}
