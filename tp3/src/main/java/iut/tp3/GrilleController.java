package iut.tp3;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class GrilleController implements Initializable {
	Label labelArray[][]= new Label[3][3];
	private @FXML GridPane grille;
	private GrilleModel grillemodel;
	public GrilleController(GrilleModel grillemodel_) {
		this.grillemodel=grillemodel_;
	}
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		grille.setStyle("-fx-background-color: seashell");
		for(int i = 0; i<3; i++) {
			for(int j = 0; j<3; j++) {
				Label lab = new Label();
				grillemodel.getSimpleStringProperty(i, j).addListener( (obs, precedente, nouvelle) ->
				System.out.printf("V4 passe de %s à %s\n", precedente, nouvelle) );
				lab.setOnMouseClicked(event_bonjour -> {
				lab.setText("Bonjour");
				
				});
				lab.setMaxSize(1000, 1000);
				lab.setAlignment(Pos.CENTER);
				labelArray[i][j]=lab;
				grille.add(lab, j, i);
				labelArray[i][j].setText(grillemodel.getCase(j, i));
			}
		}
	}
}
