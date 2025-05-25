package fr.iutgon.tp6;

import java.net.URL;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;

import fr.iutgon.tp6.modele.FabriqueProduits;
import fr.iutgon.tp6.modele.Ligne;
import fr.iutgon.tp6.modele.Produit;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.value.ObservableNumberValue;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.ChoiceBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.Callback;
import javafx.util.StringConverter;
import javafx.util.converter.IntegerStringConverter;

public class FactureController implements Initializable {
	public TableView<Ligne> table;
	public TableColumn<Ligne, Integer> qte;
	public TableColumn<Ligne, Produit> produit;
	public TableColumn<Ligne, Number> prixUnitaire;
	public TableColumn<Ligne, Number> totalHT;
	public TableColumn<Ligne, Number> totalTTC;
	public TextField sommeFacture = new TextField("0");
	private String sommeString = "";
	private SimpleFloatProperty somme = new SimpleFloatProperty();
	

	private ObservableList<SimpleFloatProperty> valeursPrix = FXCollections.observableArrayList();


	/**
	 * Called to initialize a controller after its root element has been completely
	 * processed.
	 * 
	 * @param location  The location used to resolve relative paths for the root
	 *                  object, or {@code null} if the location is not known.
	 * @param resources The resources used to localize the root object, or
	 *                  {@code null} if
	 */
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		qte.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
		this.produit.setCellValueFactory(
				new Callback<TableColumn.CellDataFeatures<Ligne, Produit>, ObservableValue<Produit>>() {
					@Override
					public ObservableValue<Produit> call(CellDataFeatures<Ligne, Produit> param) {
						// TODO Auto-generated method stub
						return param.getValue().produitProperty();
					}
				});
		this.prixUnitaire.setCellValueFactory(
				new Callback<TableColumn.CellDataFeatures<Ligne, Number>, ObservableValue<Number>>() {

					@Override
					public ObservableValue<Number> call(CellDataFeatures<Ligne, Number> param) {
						// TODO Auto-generated method stub
						return Bindings.select(param.getValue().produitProperty(), "prix");
						
					}

				});
		this.totalHT.setCellValueFactory(
				new Callback<TableColumn.CellDataFeatures<Ligne, Number>, ObservableValue<Number>>() {

					@Override
					public ObservableValue<Number> call(CellDataFeatures<Ligne, Number> param) {
						// TODO Auto-generated method stub
						return param.getValue().totalHTProperty();
					}

				});
		this.totalTTC.setCellValueFactory(
				new Callback<TableColumn.CellDataFeatures<Ligne, Number>, ObservableValue<Number>>() {

					@Override
					public ObservableValue<Number> call(CellDataFeatures<Ligne, Number> param) {
						// TODO Auto-generated method stub
						return param.getValue().totalTTCProperty();
					}

				});
		produit.setCellFactory(ChoiceBoxTableCell.forTableColumn(new StringConverter<Produit>() {

			@Override
			public String toString(Produit produit) {
				// TODO Auto-generated method stub
				return produit.getNom();
			}

			@Override
			public Produit fromString(String string) {
				boolean test = false;
				int i = 0;
				
				List<Produit> list = FabriqueProduits.getProduits();
				
				for (Produit p : list) {
					if (p.getNom() == string) return p;
				}
				        
				while (test != true) {
					if (list.get(i).getNom() == string) {
						return list.get(i);
					}
					i++;
				}
				return null;
			}

		}, FXCollections.observableArrayList(FabriqueProduits.getProduits())));
	}

	public void onAjouter(ActionEvent actionEvent) {
		Random rand = new Random();
		Ligne ligne = new Ligne(rand.nextInt(101), new Produit("Bijou", 123.45f, 1.33f));
		this.table.getItems().add(ligne);
		qte.setCellValueFactory(new PropertyValueFactory<>("qte"));

		SimpleFloatProperty somme = new SimpleFloatProperty(0);
		System.out.print(somme);
		if(sommeFacture.textProperty().get() == "" || sommeFacture.textProperty().get().isEmpty()) {
			System.out.print("vide");

			somme.setValue(0);
		} else {
			System.out.print("\n"+sommeFacture.textProperty().get()+"\n");
			
			somme.setValue(Float.valueOf(sommeFacture.textProperty().get()));
		}
		System.out.print(somme);
		
		sommeFacture.textProperty().bind(Bindings.add(ligne.getTotalTTC().floatValue(),somme).asString());

	}
}
