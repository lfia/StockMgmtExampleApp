package proj;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import javax.swing.*;
import java.net.URL;
import java.util.ResourceBundle;

public class EmployeeFormController extends Buttons implements Initializable {
    @FXML private TextField nameField;
    @FXML private TextField usernameField;
    @FXML private TextField passwordField;
    @FXML private RadioButton adminRadioButton;
    @FXML private Button addButton;
    @FXML private Button cancelButton;
    @FXML private TextArea outputArea;

    // addEmployeeButtonClicked
    //  - Main method used to handle the "Add Employee" button being clicked.
    @FXML
    protected void addEmployeeButtonClicked(ActionEvent event) {
        if (isFieldsValidated()) {
            // Create new Employee obj and set name, gender, and dept to values from the corresponding fields
            Employee employeeToAdd = new Employee();
            employeeToAdd.setName(nameField.getText());
            employeeToAdd.setUsername(usernameField.getText());
            employeeToAdd.setPassword(passwordField.getText());

            // Ternary operator works like... if statement  ?  [do this]  :  [else do this]
            String buttonSelection = adminRadioButton.isSelected() ? "Admin" : "User";
            employeeToAdd.setIsAdmin(buttonSelection);

            // Add the employee obj to the actual MySQL
            DatabaseConnection.addEmployeeToDatabase(employeeToAdd);
            updateDatabaseContentsText();

            // Reset the fields back to blank ready to be used again
            passwordField.setText("");
            nameField.setText("");
            usernameField.setText("");
            adminRadioButton.setSelected(false);
        } else {
            JOptionPane.showMessageDialog(null, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // cancelButtonClicked
    //  - Main method used to handle the "Cancel" button being clicked and return to the
    //    home screen.

    @FXML
    protected void cancelButtonClicked(ActionEvent event) throws Exception {

        cancelButton();

    }

    // isFieldsValidated
    //  - Returns a BOOLEAN value as to whether the employee fields have valid text
    //    in them or not
    private boolean isFieldsValidated() {
        boolean result;
        if (usernameField.getText().isEmpty() || nameField.getText().isEmpty() || passwordField.getText().isEmpty()) {
            result = false;
        } else {
            result = true;
        }
        return result;
    }

    // updateDatabaseContentsText
    //  - Sets the text of the outputArea field to be equal to all employee information
    private void updateDatabaseContentsText() {

        // Update the Database contents by getting ALL employee info from the MySQL database
        outputArea.setText(DatabaseConnection.getAllEmployeeInformation());
    }

    // init
    //  - called when this class is first initialized
    public void initialize(URL location, ResourceBundle resources) {

        // When first created, call updateDatabaseContentsText to show the user
        // the initial contents
        updateDatabaseContentsText();
    }
}
