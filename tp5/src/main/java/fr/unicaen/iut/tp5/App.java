package fr.unicaen.iut.tp5;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;



public class App extends Application {
	private static Scene scene;
	@Override
	public void start(Stage primaryStage) throws Exception {
		scene = new Scene(loadFXML("vueMain"), 640, 480);
		primaryStage.setScene(scene);

		primaryStage.show();
	}
	
	private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        fxmlLoader.setController(new ControleurDemineur());
        return fxmlLoader.load();
    }
	
	public static void main(String[] args) {
        launch();
    }
}
