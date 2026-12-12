package cl.doggiewalker;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Mainapp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/doggiewalker/view/Gestor_Pedidos.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Doggie Walker");
        stage.setScene(scene);
        stage.show();
    }
}