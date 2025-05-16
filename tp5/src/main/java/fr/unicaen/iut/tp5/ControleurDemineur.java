package fr.unicaen.iut.tp5;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.MapChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;

public class ControleurDemineur implements Initializable {

	private ModeleDemineur modele;
	private @FXML TextField nbMarquesTextField;
	private @FXML TextField nbInconnuesTextField;
	private @FXML GridPane centerGridPane;
	private @FXML ToggleGroup difficultyRadioMenuItem;
	
	
    @java.lang.Override
    public void initialize(URL location, ResourceBundle resources) {

    	this.modele=new ModeleDemineur(0, 0, 0);
    	nbMarquesTextField.textProperty().bind(modele.nbMarquesProperty().asString());
    	nbInconnuesTextField.textProperty().bind(modele.nbMarquesProperty().asString());
    	difficultyRadioMenuItem.getProperties().addListener(initGrille(difficultyRadioMenuItem.getUserData()));
    	
    	GridPane.clearConstraints(centerGridPane);
    	int data[]=ModeleDemineur.parseUserData(difficultyRadioMenuItem.getUserData().toString());
    	this.modele=new ModeleDemineur(data[0],data[1], data[2]);
    	
    }


	private MapChangeListener<? super Object, ? super Object> initGrille(Object userData) {
		// TODO Auto-generated method stub
		return null;
	}
}
