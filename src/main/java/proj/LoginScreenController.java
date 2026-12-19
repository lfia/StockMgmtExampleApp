package proj;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import javax.swing.*;
import java.util.List;

public class LoginScreenController {

    @FXML
    private TextField userTextField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label actionTarget;
    @FXML
    private Button loginButton;

    @FXML
    protected void handlePasswordKeyPress(KeyEvent event) throws Exception {

        // Verify the "Enter" key was pressed
        if (event.getCode() == KeyCode.ENTER) {
            handleSignInButtonAction();
        }
    }

    // handleSignInButtonAction
    //  - Main method to handle when the user clicks the sign-in button on the
    //    login window.
    @FXML
    protected void handleSignInButtonAction() throws Exception {

        // Instantiate DatabaseConnection object to trigger Hibernate
        DatabaseConnection.openDBSession();

        // Check whether login + password exist within our employee table
        String userName = userTextField.getText();
        String passWord = passwordField.getText();  // TODO - this should be hashed instead of plain text but that's not my problem

        if (isValidUser(userName, passWord)) {

            // Create a handle to the parent stage of the login button
            // Remembers the stage In Which the button has been pressed
            Stage thisStage = (Stage) loginButton.getScene().getWindow();

            // Define the welcome message to show in the home screen
            String welcomeMessage = "hello, " + userTextField.getText();

            // Create new FXMLLoader object
            FXMLLoader loader;
            if (isUserAdmin(userName)) {
                loader = new FXMLLoader(getClass().getResource("/fxml/HomeScreen.fxml"));
            } else {
                loader = new FXMLLoader(getClass().getResource("/fxml/HomeScreenUser.fxml"));
            }
            Parent root = loader.load();

            // Get controller of the FXMLLoader and then get user data
            HomeScreenController thisController = loader.getController();
            thisController.updateWelcomeMessage(welcomeMessage);

            // Create new scene obj
            Scene changeScene = new Scene(root, 600, 300);

            // Get corresponding style sheet you want to apply to above scene obj
            changeScene.getStylesheets().add(getClass().getResource("/css/login.css").toExternalForm());

            // Set the scene of the stage and show it to user
            thisStage.setScene(changeScene);
            thisStage.show();

        } else {
            // report to user
            JOptionPane.showMessageDialog(null, "Invalid username or password");
        }

    }

    private static boolean isValidUser(String thisUN, String thisPW) {

        // Get a list of all employees in our database
        List<Employee> allEmployees = DatabaseConnection.getAllEmployees();

        // Default values
        boolean userMatchFound = false;
        boolean result = false;

        // Check if username matches
        // "For each Employee object, called "thisEmployee" in our list "allEmployees" do ..."
        for (Employee thisEmployee : allEmployees) {
            // Get current employee
            if (thisEmployee.getUsername().equals(thisUN)) {
                userMatchFound = true;
                break;
            }
        }

        // Check if password matches
        if (userMatchFound) {
            for (Employee thisEmployee : allEmployees) {
                if (thisEmployee.getPassword().equals(thisPW)) {
                    result = true;
                    break;
                }
            }
        }
        return result;
    }

    private static boolean isUserAdmin(String thisUN) {

        // Get list of all employees
        List<Employee> allEmployees = DatabaseConnection.getAllEmployees();

        // Search list of employees until a match is found
        boolean userMatchFound = false;
        boolean result = false;

        for (Employee thisEmployee : allEmployees) {
            if (thisEmployee.getUsername().equals(thisUN)) {
                userMatchFound = true;

                // Convert admin string into boolean
                String adminText = thisEmployee.getIsAdmin();
                if (adminText.equalsIgnoreCase("admin")) {
                    result = true;
                } else {
                    result = false;
                }
            }
        }
        return result;
    }

}
