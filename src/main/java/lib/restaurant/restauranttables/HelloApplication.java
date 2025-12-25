package lib.restaurant.restauranttables;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Pane root = new Pane();

        root.getChildren().addAll(
                new TableViewNode("B1", 900, 90),
                new TableViewNode("B2", 500, 90),
                new TableViewNode("B3", 100, 90),
                new TableViewNode("B4", 100, 500)
        );

        Scene scene = new Scene(root, 1200, 800);
        stage.setScene(scene);
        stage.setTitle("Restaurant Tables");
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}