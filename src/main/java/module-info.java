module com.proinceringenieros.git_colaboracion_intel_ij {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.proinceringenieros.git_colaboracion_intel_ij to javafx.fxml;
    exports com.proinceringenieros.git_colaboracion_intel_ij;
}