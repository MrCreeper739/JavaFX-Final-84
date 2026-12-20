module javafx.exam {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.oracle.database.jdbc;
    requires transitive javafx.graphics;

    opens javafx.exam;
    exports javafx.exam;
}
