package de.pabulaner.openurifx;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.awt.Desktop;
import java.awt.Toolkit;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.logging.FileHandler;
import java.util.logging.Logger;

public class OpenUriFxApp extends Application {

    private static final Logger LOGGER = Logger.getLogger(OpenUriFxApp.class.getName());

    static {
        try {
            LOGGER.addHandler(new FileHandler("/tmp/OpenUriFxApp-" + System.currentTimeMillis() + ".log"));
        } catch (IOException e) {
            LOGGER.severe(e.getMessage());
        }
    }

    private static final StringProperty textProperty = new SimpleStringProperty("No URI yet...");

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        BorderPane pane = new BorderPane();
        Label label = new Label();
        label.textProperty().bind(textProperty);
        pane.setCenter(label);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.setHeight(300);
        stage.setWidth(600);
        stage.setTitle("JavaFX says hello");
        stage.show();

        registerHandler();
    }

    private static void registerHandler() {
        Desktop.getDesktop().setOpenURIHandler(e -> {
            Platform.runLater(() -> {
                log("Uri: '" + e.getURI() + "'");
            });
        });
    }

    private static void log(String msg) {
        LOGGER.info(msg);
        textProperty.setValue(textProperty.getValueSafe() + "\n" + msg);
    }
}
