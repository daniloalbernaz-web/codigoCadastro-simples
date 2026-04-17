package com.clscompany.atividade10;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

public class PrimaryController {

    @FXML
    ImageView logo;
    
    @FXML
    Button bt1;
    
    @FXML
    Button bt2;
    
    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
    
    @FXML
    private void switchToTerciary() throws IOException {
        App.setRoot("terciary");
    }
    
    @FXML
    public void initialize(){
        logo.setImage(new javafx.scene.image.Image(getClass().getResource("logo.png").toExternalForm()));
        logo.setFitHeight(180);
        logo.setFitWidth(360);
        bt1.setStyle("-fx-background-color: orange;" + "-fx-text-fill: white;");
        bt2.setStyle("-fx-background-color: orange;" + "-fx-text-fill: white;");
    }
}
