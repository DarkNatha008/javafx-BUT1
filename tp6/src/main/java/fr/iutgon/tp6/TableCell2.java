package fr.iutgon.tp6;

import java.text.NumberFormat;

import fr.iutgon.tp6.modele.Ligne;
import javafx.geometry.Pos;
import javafx.scene.control.TableCell;

public class TableCell2 extends TableCell<Ligne, Number> {
    @Override
    protected void updateItem(Number item, boolean empty) {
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