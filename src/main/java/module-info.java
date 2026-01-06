module ec.edu.espoch.cprogramas {
    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.cprogramas to javafx.fxml;
    exports ec.edu.espoch.cprogramas;
}
