package fr.iutgon.tp6;

import java.text.NumberFormat;

import javafx.geometry.Pos;
import javafx.scene.control.TableCell;

public class TableCell2<Ligne, Float> extends TableCell<Ligne, Float>{
	public void updateItem(Float item, boolean empty) {
		super.updateItem(item, empty);
		
		if(empty || item==null) {
			setGraphic(null); setText(null);
		} else {
			setText(String.format("%.2f €", item.floatValue()));

		}

	}
	
	public TableCell2() {
		this.setAlignment(Pos.CENTER_RIGHT);
	}
}
