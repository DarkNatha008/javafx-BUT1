package iut.tp3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    static GrilleModel grillemodel = new GrilleModel();
    static GrilleController grillecontroller = new GrilleController(grillemodel);
    @Override
    public void start(Stage stage) throws IOException {
        
        
        
        scene = new Scene(loadFXML("primary"), 640, 480);
        stage.setScene(scene);

        
        stage.show();
        
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        fxmlLoader.setController(grillecontroller);
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}