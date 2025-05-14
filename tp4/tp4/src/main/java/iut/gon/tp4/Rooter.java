package iut.gon.tp4;

import javafx.scene.Parent;

public class Rooter {
	private static Parent grilleRootStatic;
	public Parent getGrilleRootStatic() {
		return grilleRootStatic;
	}
	public void setGrilleRootStatic(Parent grilleRootStatic) {
		this.grilleRootStatic=grilleRootStatic;
	}
}
