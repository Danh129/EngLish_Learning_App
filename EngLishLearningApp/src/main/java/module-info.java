module com.ltd.englishlearningapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.ltd.englishlearningapp to javafx.fxml;
    exports com.ltd.englishlearningapp;
}
