package iut.gon.tp2;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class TP2App extends Application {

  private BorderPane contenu;
  private ListView<String> gauche;
  private ListView<String> droite;
  private Button versGauche;
  private Button versDroite;
  private Button retireTout;
  private Button ajouteTout;

  @Override
  public void start(Stage stage) throws IOException {
    FXMLLoader fxmlLoader = new FXMLLoader(TP2App.class.getResource("Tp2.fxml"));
    contenu = fxmlLoader.load();
    Scene scene = new Scene(contenu);
    extraitIds(scene);

    prepareMenus((MenuBar) scene.lookup("#menus"));
    prepareListe();
    prepareBoutons();
    prepareFermeture(stage);

    stage.setTitle("Gestion de groupe");
    stage.setScene(scene);
    stage.show();
  }

  /** Prépare la fenêtre pour demander confirmation avant fermeture */
  private void prepareFermeture(Stage stage) {
    stage.setOnCloseRequest(event_close -> {
    	Alert alert_close_confirmations = new Alert(AlertType.CONFIRMATION, "Voulez-vous vraiment fermer ?", ButtonType.YES, ButtonType.NO);
    	alert_close_confirmations.setTitle("Demande de confirmation");
    	if(alert_close_confirmations.showAndWait().orElse(ButtonType.NO)==ButtonType.NO) {
    		event_close.consume();
    	}
    	});
  }

  /** Prépare les actions des boutons */
  private void prepareBoutons() {
    ajouteTout.setOnAction(this::onAjouteTout);
    retireTout.setOnAction(this::onRetireTout);
    versGauche.setOnAction(this::versGauche);
    versDroite.setOnAction(this::versDroite);
  }

  /** Ajoute tous les éléments de gauche dans la liste de droite
   Active le bouton "Retirer tout" et désactive le bouton "Ajouter tout" */
  private void onAjouteTout(ActionEvent actionEvent) {
    droite.getItems().addAll(gauche.getItems());
    gauche.getItems().clear();
    ajouteTout.setDisable(true);
    retireTout.setDisable(false);
  }

  /** Ajoute tous les éléments de droite dans la liste de gauche
   Active le bouton "Ajouter tout" et désactive le bouton "Retirer tout" */
  private void onRetireTout(ActionEvent actionEvent) {
	 gauche.getItems().addAll(droite.getItems());
	 droite.getItems().clear();
	 ajouteTout.setDisable(false);
	 retireTout.setDisable(true);
  }
  
  
  private void versGauche(ActionEvent actionEvent) {
	  int index = droite.getSelectionModel().getSelectedIndex();
		if(index!=-1) {
			gauche.getItems().add(droite.getItems().get(index));
			droite.getItems().remove(index);
			
		}
		droite.getSelectionModel().clearSelection();
		if(droite.getItems().isEmpty()) {
			retireTout.setDisable(true);
		}
		if(gauche.getItems().isEmpty()!=true) {
			ajouteTout.setDisable(false);
		}
	  }
  

  private void versDroite(ActionEvent actionEvent) {
	int index = gauche.getSelectionModel().getSelectedIndex();
	if(index!=-1) {
		droite.getItems().add(gauche.getItems().get(index));
		gauche.getItems().remove(index);
		
	}
	gauche.getSelectionModel().clearSelection();
	if(gauche.getItems().isEmpty()) {
		ajouteTout.setDisable(true);
	}
	if(droite.getItems().isEmpty()!=true) {
		retireTout.setDisable(false);
	}
  }


  /** Prépare les menus et leurs événements */
  private void prepareMenus(MenuBar menus) {
    Menu menu_fich = new Menu("_Fichiers");
    Menu menu_aide = new Menu("_Aide");
    menus.getMenus().addAll(menu_fich, menu_aide);
    MenuItem menu_item_quit = new MenuItem("Quitter");
    MenuItem menu_item_about = new MenuItem("À propos");
    menu_fich.getItems().add(menu_item_quit);
    menu_aide.getItems().add(menu_item_about);
    menu_item_quit.setOnAction((event_quit) -> {
    	Platform.exit();
    });
    menu_item_about.setOnAction((event_about) -> {
    	Alert alert_about = new Alert(AlertType.NONE, "Fait par...vous !", ButtonType.CLOSE);
    	alert_about.setTitle("À propos");
    	alert_about.show();
    	
    });
    
  }

  /**
   Remplit la liste de gauche avec des valeurs
   Active le bouton "Ajouter tout"
   */
  private void prepareListe() {
    String str_list_1 = "HOI IV";
    String str_list_2 = "EU IV";
    String str_list_3 = "CK III";
    gauche.getItems().addAll(str_list_1,str_list_2,str_list_3);
    ajouteTout.setDisable(false);
  }

  private void extraitIds(Scene scene) {
    gauche = (ListView<String>) scene.lookup("#gauche");
    droite = (ListView<String>) scene.lookup("#droite");
    versGauche = (Button) scene.lookup("#versGauche");
    versDroite = (Button) scene.lookup("#versDroite");
    retireTout = (Button) scene.lookup("#retireTout");
    ajouteTout = (Button) scene.lookup("#ajouteTout");
  }

  public static void main(String[] args) {
    launch();
  }
}
