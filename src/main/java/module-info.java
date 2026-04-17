module com.clscompany.atividade10 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.clscompany.atividade10 to javafx.fxml;
    exports com.clscompany.atividade10;
}
