package proj;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class HomeScreenController {

    @FXML private Label welcomeMessage;
    @FXML private Button signOutButton;
    @FXML private Button employeeFormButton;
    @FXML private Button stockButton;

    // getUserData
    //  - Main method used to update welcome message based on input string
    public void updateWelcomeMessage(String information)
    {
        welcomeMessage.setText(information);
    }

    @FXML
    // handleSignOutButtonClicked
    //  - Main method used when the "sign out" button is clicked on the home screen
    //    This should return the view back to the login screen
    protected void handleSignOutButtonClicked(ActionEvent event) throws Exception {

        // close DataBase Connection MySQL
        DatabaseConnection.closeDBSession();

        // Create a handle to the parent stage of the sign out button
        // Remembers the stage In Which the button has been pressed
        Stage thisStage = (Stage) signOutButton.getScene().getWindow();

        // Get parent
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/LoginScreen.fxml"));

        // Create new scene obj
        Scene changeScene = new Scene(root, 300, 275);

        // Get corresponding style sheet you want to apply to above scene obj
        changeScene.getStylesheets().add(getClass().getResource("/css/login.css").toExternalForm());

        // Set the scene of the stage and show it to user
        thisStage.setScene(changeScene);
        thisStage.show();
    }

    @FXML
    // handleEmployeeFormButtonClicked
    //  - Main method used when the "sign out" button is clicked on the home screen
    //    This should return the view back to the login screen
    protected void handleEmployeeFormButtonClicked(ActionEvent event) throws Exception {

        // Create a handle to the parent stage of the sign out button
        // Remembers the stage In Which the button has been pressed
        Stage thisStage = (Stage) employeeFormButton.getScene().getWindow();

        // Get parent
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/EmployeeForm.fxml"));

        // Create new scene obj
        Scene changeScene = new Scene(root, 300, 500);

        // Get corresponding style sheet you want to apply to above scene obj
        changeScene.getStylesheets().add(getClass().getResource("/css/login.css").toExternalForm());

        // Set the scene of the stage and show it to user
        thisStage.setScene(changeScene);
        thisStage.show();
    }

    @FXML
    // handleStockButtonClicked
    //  - Main method used when the "sign out" button is clicked on the home screen
    //    This should return the view back to the login screen
    protected void handleStockButtonClicked(ActionEvent event) throws Exception {

        // Create a handle to the parent stage of the sign out button
        // Remembers the stage In Which the button has been pressed
        Stage thisStage = (Stage) stockButton.getScene().getWindow();

        // Get parent
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/StockMgmtScreen.fxml"));

        // Create new scene obj
        Scene changeScene = new Scene(root, 1000, 600);

        // Get corresponding style sheet you want to apply to above scene obj
        changeScene.getStylesheets().add(getClass().getResource("/css/login.css").toExternalForm());

        // Set the scene of the stage and show it to user
        thisStage.setScene(changeScene);
        thisStage.show();
    }



}
