/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.clscompany.atividade10;

/**
 *
 * @author aluno
 */
public class Reserva {
     private String nome;
     private String destino;
     private String viagem;
     private Boolean seguro;
     

    public Reserva(String nome, String destino, String viagem, Boolean seguro) {
        this.nome = nome;
        this.destino = destino;
        this.viagem = viagem;
        this.seguro = seguro;
    }

    public Boolean getSeguro() {
        return seguro;
    }

    public void setSeguro(Boolean seguro) {
        this.seguro = seguro;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getViagem() {
        return viagem;
    }

    public void setViagem(String viagem) {
        this.viagem = viagem;
    }
    
    
}
