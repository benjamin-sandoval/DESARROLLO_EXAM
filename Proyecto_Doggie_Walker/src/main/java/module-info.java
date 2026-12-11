module org.example.proyecto_doggie_walker {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.mongodb.driver.sync.client;
    requires org.mongodb.driver.core;
    requires org.mongodb.bson;

    opens org.example.proyecto_doggie_walker to javafx.fxml, javafx.base;
    exports org.example.proyecto_doggie_walker;
}