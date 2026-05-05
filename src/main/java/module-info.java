module com.example.userlogin {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens com.example.userlogin to javafx.fxml;
    exports com.example.userlogin;
}