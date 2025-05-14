package iut.gon.tp4;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class TableController {
  public Label nbNulles;
  private Scores scores;
  private @FXML MenusController menusController;
  
  @FXML public TableView<Scores.Entree> table;


  public void onFermer(ActionEvent event) throws IOException {
	  /*FXMLLoader fxmlLoadGrille = new FXMLLoader(Scores.class.getResource("grille.fxml"));
	  GrilleController grilleController = new GrilleController(scores);
	  fxmlLoadGrille.setController(grilleController);
	  Parent fxmlLoad = fxmlLoadGrille.load();
	  
	  System.out.println(table.getScene().getRoot().getClass());
	  table.getScene().getRoot()
	  table.getScene().setRoot(fxmlLoad);*/
	  Rooter r = new Rooter();
	  table.getScene().setRoot(r.getGrilleRootStatic());
	  
	  
  }

  public void onReinit(ActionEvent event) {
    scores.reinitialiser();
  }

  public void setScores(Scores scores) {
    this.scores = scores;
    table.setItems(scores.getScores());
    table.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("joueur"));
    table.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("victoires"));
    nbNulles.textProperty().set(String.valueOf(scores.getNulles()));
  }
}
