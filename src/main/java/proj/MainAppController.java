package proj;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class MainAppController {

    @FXML
    private TextField userTextField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label actionTarget;
    @FXML
    private Button loginButton;

    // handleSignInButtonAction
    //  - Main method to handle when the user clicks the sign-in button on the
    //    login window.
    @FXML
    protected void handleSignInButtonAction(ActionEvent event) throws Exception {
        actionTarget.setText("Sign In button pressed");

        // Create a handle to the parent stage of the login button
        // Remembers the stage In Which the button has been pressed
        Stage thisStage = (Stage) loginButton.getScene().getWindow();

        // Creates new FXMLLoader object
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/HomeScreen.fxml"));
        Parent root = loader.load();

        // Define the welcome message to show in the home screen
        String welcomeMessage = "Hello, " + userTextField.getText();

        // TODO - Implement method to determine if user is admin or not, so we know whether
        //        to show them the "Employee Form" button or not.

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
    }




}
