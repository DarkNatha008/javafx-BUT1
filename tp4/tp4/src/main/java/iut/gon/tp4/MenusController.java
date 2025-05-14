package iut.gon.tp4;


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;


public class MenusController {
	private GrilleModel modele;
	private Scores table;
	private GridPane grille;
	
	@FXML
	  public void onMenuNouvelle(ActionEvent evt) {
	    modele.nouvellePartie();
	  }
	  @FXML
	  public void onMenuTable(ActionEvent evt) throws IOException {
	    FXMLLoader fxmlLoadTable = new FXMLLoader(Scores.class.getResource("table.fxml"));
	    Parent fxmlLoad = fxmlLoadTable.load();
	    TableController tableController = fxmlLoadTable.getController();
	    tableController.setScores(table);
	    Rooter r = new Rooter();
	    r.setGrilleRootStatic(grille.getParent());
	    grille.getScene().setRoot(fxmlLoad);
	    
	  }

	  @FXML
	  public void onMenuQuitter(ActionEvent evt) {
	    Platform.exit();
	  }
	  public void setParams(GrilleModel grilleModel, Scores scores, GridPane grille) {
		  this.modele=grilleModel;
		  this.table=scores;
		  this.grille=grille;
		  
	  }
}
