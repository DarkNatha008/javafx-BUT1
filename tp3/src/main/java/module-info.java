module iut.tp3 {
    requires javafx.controls;
    requires javafx.fxml;
	requires javafx.graphics;

    opens iut.tp3 to javafx.fxml;
    exports iut.tp3;
}
