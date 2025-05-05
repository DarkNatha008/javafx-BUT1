module iut.tp3 {
    requires javafx.controls;
    requires javafx.fxml;
	requires javafx.graphics;
	requires javafx.base;

    opens iut.tp3 to javafx.fxml;
    exports iut.tp3;
}
