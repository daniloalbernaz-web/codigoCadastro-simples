package com.clscompany.atividade10;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class TerciaryController {

    @FXML
    Label texto;
    
    @FXML
    Button bt1;
    
    @FXML
    private TableView<Reserva> tabela;
    @FXML
    private TableColumn<Reserva, String> TBNome;
    @FXML
    private TableColumn<Reserva, String> TBDestino;
    @FXML
    private TableColumn<Reserva, String> TBViagem;
    @FXML
    private TableColumn<Reserva, Boolean> TBSeguro;
    
    @FXML
    public void initialize(){
        TBNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        
        TBDestino.setCellValueFactory(new PropertyValueFactory<>("destino"));
        
        TBViagem.setCellValueFactory(new PropertyValueFactory<>("viagem"));
        
        TBSeguro.setCellValueFactory(new PropertyValueFactory<>("seguro"));
                
        tabela.setItems(App.ListaReservas);
        
        texto.setStyle("-fx-text-fill: white;");
        texto.setScaleY(2);
        texto.setScaleX(2);
        bt1.setStyle("-fx-background-color: orange;" + "-fx-text-fill: white;");
    }
    
    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
}