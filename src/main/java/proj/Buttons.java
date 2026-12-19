package proj;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class Buttons {
    @FXML private Button cancelButton;

    @FXML
    public void cancelButton() throws Exception {
        // Create a handle to the parent stage of the cancel button
        // Remembers the stage In Which the button has been pressed
        Stage thisStage = (Stage) cancelButton.getScene().getWindow();

        // Get parent
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/HomeScreen.fxml"));

        // Create new scene obj
        Scene changeScene = new Scene(root, 600, 300);

        // Get corresponding style sheet you want to apply to above scene obj
        changeScene.getStylesheets().add(getClass().getResource("/css/login.css").toExternalForm());

        // Set the scene of the stage and show it to user
        thisStage.setScene(changeScene);
        thisStage.show();
    }
}
