package com.miageholding.gestionparc;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class MainApplication extends Application {
    
    private static Stage primaryStage;
    
    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        primaryStage.setTitle("Gestion Parc Automobile - MIAGE Holding");
        primaryStage.setResizable(true);
        primaryStage.setWidth(1200);
        primaryStage.setHeight(800);
        
        Scene scene = new Scene(loadFXML("login"));
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
        
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    public static Parent loadFXML(String fxml) throws Exception {
        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("/views/" + fxml + ".fxml"));
        return loader.load();
    }
    
    public static void showView(String fxml) throws Exception {
        Scene scene = new Scene(loadFXML(fxml));
        scene.getStylesheets().add(MainApplication.class.getResource("/css/style.css").toExternalForm());
        primaryStage.setScene(scene);
    }
    
    public static Stage getPrimaryStage() {
        return primaryStage;
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}