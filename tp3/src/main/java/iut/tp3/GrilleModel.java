package iut.tp3;

import javafx.beans.property.SimpleStringProperty;

public class GrilleModel {
	private SimpleStringProperty simpleStringPropertyTab[][] = new SimpleStringProperty[3][3];
	
	
	/*private String string[][] = {{"a","b","c"},{"d","e","f"},{"g","h","i"}};
	
	public String getCase(int lg, int col) {
		return this.string[lg][col];
	}
	public void setCase(int lg, int col, String texte) {
		this.string[lg][col]=texte;
	}*/
	
	public SimpleStringProperty getCase(int lg, int col) {
		return this.simpleStringPropertyTab[lg][col];
	}
	public void setCase(int lg, int col, String texte) {
		this.simpleStringPropertyTab[lg][col].setValue(texte);
	}
	
	public GrilleModel() {
		for(int i = 0; i<3; i++) {
			for(int j = 0; j<3; j++) {
				simpleStringPropertyTab[i][j] = new SimpleStringProperty("");
			}
		}
	}
	public SimpleStringProperty getSimpleStringProperty(int index_1, int index_2) {
		return simpleStringPropertyTab[index_1][index_2];
	}
	public void setSimpleStringProperty(SimpleStringProperty simpleStringProperty, int index_1, int index_2) {
		this.simpleStringPropertyTab[index_1][index_2] = simpleStringProperty;
	}
	
}
