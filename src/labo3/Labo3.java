/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labo3;

import java.util.Random;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author 6233415
 */
public class Labo3 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
        // TODO code application logic here
    }

    @Override
    public void start(Stage stage){
        
        BorderPane root = new BorderPane();
        Scene scene = new Scene(root, 250, 300);
        stage.setTitle("Java Games");
        
        VBox middle = new VBox();
        middle.setAlignment(Pos.CENTER);
        Label top = new Label("Random Game");
        Label bottom = new Label("Waiting...");
        Label lblImage = new Label();
        
        middle.getChildren().add(lblImage);
        root.setTop(top);
        root.setBottom(bottom);
        root.setCenter(middle);
        
        // creating random numbers
        Random random = new Random();
        int randomNumber = random.nextInt(120 - 101 + 1) + 101;
        
        Image image = new Image("file:Images/" + randomNumber  + ".jpg");
        lblImage.setGraphic(new ImageView(image));
        
        stage.setScene(scene);
        stage.show();
    }
}
