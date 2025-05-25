package fr.unicaen.iut.tp5;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.beans.InvalidationListener;
import javafx.collections.MapChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

public class ControleurDemineur implements Initializable {

	private ModeleDemineur modele;
	private @FXML TextField nbMarquesTextField;
	private @FXML TextField nbInconnuesTextField;
	private @FXML GridPane centerGridPane;
	private @FXML ToggleGroup difficultyRadioMenuItem;
	
	private final BackgroundFill inconnu = new BackgroundFill(, null, null);
	
    @java.lang.Override
    public void initialize(URL location, ResourceBundle resources) {

    	this.modele=new ModeleDemineur(0, 0, 0);
    	
    	difficultyRadioMenuItem.selectedToggleProperty().addListener(change->{
    			initGrille(difficultyRadioMenuItem.getSelectedToggle().getUserData());
    		});

    	nbMarquesTextField.textProperty().bind(modele.nbMarquesProperty().asString());
    	nbInconnuesTextField.textProperty().bind(modele.nbInconnuesProperty().asString());
    	
    	
    }


	private void initGrille(Object userData) {

    	GridPane.clearConstraints(centerGridPane);
    	int data[]=ModeleDemineur.parseUserData(userData.toString());
    	this.modele.setTaille(data[0], data[1], data[2]);
    	
    	
    	for (int i = 0; i < data[0]; i++) {
    		ColumnConstraints colonnes = new ColumnConstraints(32);
    	    centerGridPane.getColumnConstraints().add(colonnes);
    	        
	    	for (int j = 0; j < data[1]; j++) {
	    	    RowConstraints lignes = new RowConstraints(32);
	    	    centerGridPane.getRowConstraints().add(lignes);
    	 	}
    	 }
    }
}
