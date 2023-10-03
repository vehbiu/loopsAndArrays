module me.vehbi.loopsandarrays {
    requires javafx.controls;
    requires javafx.fxml;


    opens me.vehbi.loopsandarrays to javafx.fxml;
    exports me.vehbi.loopsandarrays;
}