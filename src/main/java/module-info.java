module com.mycompany.avefresca {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.avefresca to javafx.fxml;
    exports com.mycompany.avefresca;
}
