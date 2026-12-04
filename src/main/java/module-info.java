module org.constanzavaldebenito.thereader {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;

    opens cl.duoc.thereader to javafx.fxml;
    exports cl.duoc.thereader;
}