package proj;

import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.DragEvent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javax.swing.*;
import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ResourceBundle;
import java.awt.event.*;

import static javax.swing.JOptionPane.showMessageDialog;
import static proj.Tools.*;

public class StockMgmtController extends Buttons implements Initializable {
    public TableColumn tableId;
    public TableColumn tableName;
    public TableColumn tableArea;
    public TableColumn tableQty;
    public TableColumn tableBuyPrice;
    public TableColumn tableSellPrice;

    @FXML private Button cancelButton;
    @FXML private TextField searchTextField;
    @FXML private Button newItemButton;
    @FXML private TableView stockMgmtTableView;
    @FXML private Button buyStockButton;
    @FXML private Button sellStockButton;
    @FXML private TextField buyQtyField;
    @FXML private TextField sellQtyField;
    @FXML private Button printButton;
    @FXML private Button printSelectedButton;

    @FXML
    protected void cancelButtonClicked(ActionEvent event) throws Exception {
        cancelButton();
    }

    @FXML
    protected void newItemButtonClicked(ActionEvent event) throws Exception {

        // Create new stage
        Stage newItemStage = new Stage();

        // Create FXML loader
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/AddNewItemScreen.fxml"));
        Parent root = loader.load();

        // Set window to be modal, we don't want user leaving "Add Item" screen open in the background
        newItemStage.initModality(Modality.APPLICATION_MODAL);

        // Create and set scene
        Scene newItemScene = new Scene(root, 300, 400);

        // Show stage to user
        newItemStage.setTitle("Add New Item");
        newItemStage.setScene(newItemScene);
        newItemStage.show();

        // Add event handler to listen for a button press on the new window
        newItemStage.addEventHandler(ActionEvent.ACTION, e -> {
            updateProductTable("");
        });

    }

    @FXML
    protected void handleSearchEvent(Event event) {
        String searchText = searchTextField.getText().toLowerCase();

        if (!(event instanceof KeyEvent) || ((KeyEvent) event).getCode() == KeyCode.ENTER) {

            // update TableView with user's search query
            updateProductTable(searchText);
        }


    }

    // updateProductTable
    //  - Updates the TableView to display all product information
    public void updateProductTable(String searchString) {

        // Create database connection and ask for all product information
        List<Product> listOfAllProducts = DatabaseConnection.getProductInformation(searchString);

        // Clear old items listed in the TableView
        stockMgmtTableView.getItems().clear();
        stockMgmtTableView.refresh();

        // Populate the TableView object
        for (Product thisProduct : listOfAllProducts) {
            stockMgmtTableView.getItems().add(thisProduct);
        }

    }

    // initialize
    //  - called when this class is first initialized
    public void initialize(URL location, ResourceBundle resources) {

        // Updated the TableView with all products
        updateProductTable("");

        // Add listener to the TableView so we can listen for when users select a row on the table
        ObservableList<Product> selectedItems = stockMgmtTableView.getSelectionModel().getSelectedItems();

        selectedItems.addListener(new ListChangeListener<Product>() {
            @Override
            public void onChanged(Change<? extends Product> c) {
                updateBuySellButtonInteractivity(selectedItems);
            }
        });


    }

    private void updateBuySellButtonInteractivity(List <Product> selectedItems) {
        if (!selectedItems.isEmpty()) {
            buyStockButton.setDisable(false);
            sellStockButton.setDisable(false);
            printSelectedButton.setDisable(false);
        } else {
            buyStockButton.setDisable(true);
            sellStockButton.setDisable(true);
            printSelectedButton.setDisable(true);
        }
    }

    public void buyStockButtonClicked(ActionEvent event) {
        String userQty = buyQtyField.getText();
        if (isStringNumericInteger(userQty)) {

            // Get selected item
            ObservableList<Product> listSelection = stockMgmtTableView.getSelectionModel().getSelectedItems();
            Product thisProduct = listSelection.getFirst();

            // Convert qty to integer
            Integer qty = Integer.parseInt(userQty);

            Double totalBuyPrice = thisProduct.getBuyPrice() * qty;

            if (qty > 0) {
                // Change stock level of product
                DatabaseConnection.changeStockLevel(thisProduct, qty);

                // Clear table view
                stockMgmtTableView.getItems().clear();
                stockMgmtTableView.refresh();

                // Fetch latest values from SQL database
                List<Product> listOfAllProducts = DatabaseConnection.getProductInformation("");

                // Populate the TableView object
                for (Product thisListProduct : listOfAllProducts) {
                    stockMgmtTableView.getItems().add(thisListProduct);
                }

                String messageString = "Success. Bought " + qty + " of "+ thisProduct.getName()+ " for " + totalBuyPrice + ".";
                JOptionPane.showMessageDialog(null,messageString, "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Please enter a positive integer.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Quantity must be an integer.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void sellStockButtonClicked(ActionEvent event) {
        // NOTE: Change the qty to a negative because we're taking off from the stock level
        String userQty = sellQtyField.getText();
        if (isStringNumericInteger(userQty)) {
            ObservableList<Product> listSelection = stockMgmtTableView.getSelectionModel().getSelectedItems();
            Product thisProduct = listSelection.getFirst();

            Integer currentQty = thisProduct.getQty();
            Integer qty = Integer.parseInt(userQty);
            Double totalSoldPrice = qty * thisProduct.getSalePrice();

            if ((qty > 0) && (qty <= currentQty)) {

                qty = -qty;

                DatabaseConnection.changeStockLevel(thisProduct, qty);

                stockMgmtTableView.getItems().clear();
                stockMgmtTableView.refresh();

                List<Product> listOfAllProducts = DatabaseConnection.getProductInformation("");

                for (Product thisListProduct : listOfAllProducts) {
                    stockMgmtTableView.getItems().add(thisListProduct);
                }

                // Report to user how many were sold and how much you made
                String messageString = "Success. Sold " + -qty + " of " + thisProduct.getName() + " for $" + totalSoldPrice + ".";
                JOptionPane.showMessageDialog(null,messageString, "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Sell quantity either too large or negative.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Quantity must be an integer.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    public void printAllButtonClicked(ActionEvent event) throws IOException {
        // grab info
        List<Product> listOfAllProducts = DatabaseConnection.getProductInformation("");

        // Get path to save .csv to
        String userPath = System.getProperty("user.home") + File.separator + "Desktop";

        // Get current date + time to include in filename
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter.ISO_DATE_TIME.format(currentDateTime);
        String dateString = currentDateTime.toString();
        dateString = dateString.replace(":","");
        dateString = dateString.replace(".","");
        String finalPath = userPath + File.separator + "StockReport_" + dateString + ".csv";

        BufferedWriter csvFile = null;
        csvFile = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(finalPath)));

        // Print column headers
        String colHeaders = "ID," + "Name," + "Area," + "Qty," + "BuyPrice," + "SalePrice," + "TotalValue";
        csvFile.write(colHeaders);
        csvFile.newLine();

        double totalStockValue = 0.0;
        for (Product thisProduct : listOfAllProducts) {
            double totalItemValue = thisProduct.getQty() * thisProduct.getSalePrice();
            String info = thisProduct.getProductID() + "," + "\"" + thisProduct.getName() + "\"" + "," + thisProduct.getArea() + "," + thisProduct.getQty() + "," + thisProduct.getBuyPrice() + "," + thisProduct.getSalePrice() + "," + totalItemValue;

            csvFile.write(info);
            csvFile.newLine();

            totalStockValue += totalItemValue;
        }

        csvFile.write("Total," + totalStockValue + "\n");
        csvFile.close();

        JOptionPane.showMessageDialog(null, "All products were printed successfully.");
    }

    public void printSelectedButtonClicked(ActionEvent event) throws IOException {
        // grab info
        ObservableList<Product> listSelection = stockMgmtTableView.getSelectionModel().getSelectedItems();
        Product thisProduct = listSelection.getFirst();
        double totalItemValue = thisProduct.getQty() * thisProduct.getSalePrice();

        // Print column headers
        String colHeaders = "ID," + "Name," + "Area," + "Qty," + "BuyPrice," + "SalePrice," + "TotalValue";

        // Make string that needs to be written to CSV
        int prodID = thisProduct.getProductID();
        String info = prodID + "," + "\"" + thisProduct.getName() + "\"" + "," + thisProduct.getArea() + "," + thisProduct.getQty() + "," + thisProduct.getBuyPrice() + "," + thisProduct.getSalePrice() + "," + totalItemValue;

        // Get path to save .csv to
        String userPath = System.getProperty("user.home") + File.separator + "Desktop";

        // Get current date + time to include in filename
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter.ISO_DATE_TIME.format(currentDateTime);
        String dateString = currentDateTime.toString();
        dateString = dateString.replace(":","");
        dateString = dateString.replace(".","");
        String finalPath = userPath + File.separator + "StockReport_" + dateString + ".csv";

        // create csv file
        BufferedWriter csvFile = null;
        csvFile = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(finalPath)));
        csvFile.write(colHeaders);
        csvFile.newLine();
        csvFile.write(info);

        // Close .csv file since we're done writing to it
        csvFile.close();

        JOptionPane.showMessageDialog(null, "Product details were printed successfully.");
    }




}
