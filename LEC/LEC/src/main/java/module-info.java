module com.example.lec {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.xml;
    requires java.sql;

    opens com.example.lec to javafx.fxml;
    exports com.example.lec;
}