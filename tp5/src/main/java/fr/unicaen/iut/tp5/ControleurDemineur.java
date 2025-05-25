package fr.unicaen.iut.tp5;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.beans.InvalidationListener;
import javafx.collections.MapChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.TextAlignment;

public class ControleurDemineur implements Initializable {

	private ModeleDemineur modele;
	private @FXML TextField nbMarquesTextField;
	private @FXML TextField nbInconnuesTextField;
	private @FXML GridPane centerGridPane;
	private @FXML ToggleGroup difficultyRadioMenuItem;

	private final BackgroundFill inconnu = new BackgroundFill(Color.AQUA, new CornerRadii(20), null);
	private final BackgroundFill libre = new BackgroundFill(Color.LIGHTGRAY, null, null);
	private final BackgroundFill echec = new BackgroundFill(Color.RED, null, null);
	private final BackgroundFill marquée = new BackgroundFill(Color.LEMONCHIFFON, null, null);

	
	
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
    	this.modele=new ModeleDemineur(0, 0, 0);

    	nbMarquesTextField.textProperty().bind(modele.nbMarquesProperty().asString());
    	nbInconnuesTextField.textProperty().bind(modele.nbInconnuesProperty().asString());
    	
    	GridPane.clearConstraints(centerGridPane);
    	System.out.println(centerGridPane.getRowConstraints());
    	
    	int data[]=ModeleDemineur.parseUserData(userData.toString());
    	this.modele.setTaille(data[0], data[1], data[2]);
    	
    	
    	
    	for (int i = 0; i < data[1]; i++) {
    		ColumnConstraints colonnes = new ColumnConstraints(32);
    	    centerGridPane.getColumnConstraints().add(colonnes);
    	}  
	    for (int j = 0; j < data[0]; j++) {
	    	RowConstraints lignes = new RowConstraints(32);
	    	centerGridPane.getRowConstraints().add(lignes);
	    }
	    
	    for (int i = 0; i < data[0]; i++) {
    	    for (int j = 0; j < data[1]; j++) {
	    
	    	    int j_ = j;
	    	    int i_ = i;
	    	    
	    	    Label label = new Label();
	    	    label.setPrefWidth(31);
	    	    label.setPrefHeight(31);
	    	    label.backgroundProperty().set(new Background(inconnu));
	    	    label.alignmentProperty().setValue(Pos.CENTER);
	    	    label.textProperty().set("?");
	    	    label.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
	    	    	if(event.getButton()==MouseButton.PRIMARY && !(modele.estPerdu())) {
	    	    		modele.revele(i_, j_);
	    	    		if(modele.estPerdu()) {
	    	    			label.textProperty().set(modele.getText(i_, j_));
		    	    		label.backgroundProperty().set(new Background(echec));
	    	    		} else {
		    	    		label.textProperty().set(modele.getText(i_, j_));
			    	    	label.backgroundProperty().set(new Background(libre));
	    	    		}
	    	    	} else if(event.getButton()==MouseButton.SECONDARY && (modele.estRevelee(i_, j_)==false) && !(modele.estPerdu())) {
	    	    		
	    	    		if(modele.estMarquee(i_, j_)) {
	    	    			modele.marque(i_, j_);
		    	    		label.textProperty().set(modele.getText(i_, j_));
	    		    	    label.backgroundProperty().set(new Background(inconnu));
	    	    			
	    	    		} else {
	    	    			modele.marque(i_, j_);
		    	    		label.textProperty().set(modele.getText(i_, j_));
		    	    		label.backgroundProperty().set(new Background(marquée));
	    	    		}
	    	    		
	    	    	    
	    	    	}
	    	    });
	    	    centerGridPane.add(label, j_, i_);
	    	    
	    	    
	    	    
    	 	}
    	 }
    }
}
