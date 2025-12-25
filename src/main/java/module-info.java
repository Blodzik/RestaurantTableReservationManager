module lib.restaurant.restauranttables {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.ikonli.javafx;

    opens lib.restaurant.restauranttables to javafx.fxml;
    exports lib.restaurant.restauranttables;
}