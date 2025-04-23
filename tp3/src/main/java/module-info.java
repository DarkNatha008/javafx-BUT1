module iut.tp3 {
    requires javafx.controls;
    requires javafx.fxml;

    opens iut.tp3 to javafx.fxml;
    exports iut.tp3;
}
