package com.clscompany.atividade10;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SecondaryController {

    @FXML
    Button bt1;
    
    @FXML
    Button bt2;
    
    @FXML
    Label texto;
    
    @FXML
    private TextField nome;
    
    @FXML
    private TextField destino;
    
    @FXML
    private ChoiceBox<String> viagem;
    
    @FXML
    private CheckBox seguro;
    
    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
    
    @FXML
    public void Salvar() throws IOException {
        String tbnome = nome.getText();
        String tbdestino = destino.getText();
        String tbviagem = viagem.getValue();
        Boolean tbseguro = seguro.isSelected();
        
        if(tbnome.isEmpty() || tbdestino.isEmpty()) {
            Alertaerro();
        }
        else{
            Reserva novaReserva = new Reserva(tbnome, tbdestino, tbviagem, tbseguro);
            App.ListaReservas.add(novaReserva);

            Alertaacerto();
        }
    }
    
    @FXML
    public void initialize(){
        viagem.getItems().addAll("Avião", "Ônibus", "Carro");
        viagem.setValue("Avião");
        bt1.setStyle("-fx-background-color: orange;" + "-fx-text-fill: white;");
        bt2.setStyle("-fx-background-color: orange;" + "-fx-text-fill: white;");
        texto.setStyle("-fx-text-fill: white;");
        texto.setScaleY(2);
        texto.setScaleX(2);
    }
    public void Alertaerro() {
    Alert alert = new Alert(AlertType.INFORMATION);
    alert.setTitle("Erro");
    alert.setHeaderText("Falha na Reserva");
    alert.setContentText("Erro no preenchimento em algum dos campos");
    alert.showAndWait();
    }
    
    public void Alertaacerto() {
    Alert alert = new Alert(AlertType.INFORMATION);
    alert.setTitle("Sucesso");
    alert.setHeaderText("Reserva salva");
    alert.setContentText("Sua reserva foi adicionada com sucesso!");
    alert.showAndWait();
    }
}