module com.example.tp_synthese_2022 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.tp_synthese_2022 to javafx.fxml;
    exports com.example.tp_synthese_2022;
    exports com.example.pizzas;
}