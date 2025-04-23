package iut.tp3;

public class GrilleModel {
	private String string[][] = {{"a","b","c"},{"d","e","f"},{"g","h","i"}};
	public String getCase(int lg, int col) {
		return this.string[lg][col];
	}
	public void setCase(int lg, int col, String texte) {
		this.string[lg][col]=texte;
	}
	public GrilleModel() {
		
	}
	
}
