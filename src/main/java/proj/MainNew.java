package proj;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class MainNew extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {

        // Define FXML loader and source directory
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/LoginScreen.fxml"));
        Parent root = loader.load();

        // Create new scene object
        Scene scene = new Scene(root, 300, 275);
        scene.getStylesheets().add(getClass().getResource("/css/Login.css").toExternalForm());

        // Set title, initial scene, and show initial scene to user
        primaryStage.setTitle("Maria's Marvellous Maps!");
        primaryStage.setScene(scene);
        primaryStage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
