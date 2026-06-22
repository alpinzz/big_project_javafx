package lib;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Navigator {
    public static void switchScene(Node source, String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(Navigator.class.getResource(fxmlPath));

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) source.getScene().getWindow();
            stage.setScene(scene);
            stage.setMaximized(true);

            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static FXMLLoader getLoader(String fxmlPath) {
        return new FXMLLoader(Navigator.class.getResource(fxmlPath));
    }
}
