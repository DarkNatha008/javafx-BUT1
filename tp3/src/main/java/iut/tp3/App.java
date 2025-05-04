package iut.tp3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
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
        
        stage.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
        	switch (event.getText()) {
        	case "1" : grillemodel.setCase(2,0, "Touche"); break;// en bas à gauche
        	case "2" : grillemodel.setCase(2,1, "Touche"); break;// en bas
        	case "3" : grillemodel.setCase(2,2, "Touche"); break;// en bas à droite
        	case "4" : grillemodel.setCase(1,0, "Touche"); break;// à gauche
        	case "5" : grillemodel.setCase(1,1, "Touche"); break;// centre
        	case "6" : grillemodel.setCase(1,2, "Touche"); break;// à droite
        	case "7" : grillemodel.setCase(0,0, "Touche"); break;// en haut à gauche
        	case "8" : grillemodel.setCase(0,1, "Touche"); break;// en haut
        	case "9" : grillemodel.setCase(0,2, "Touche"); break;// en haut à droite
        	}
        	});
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