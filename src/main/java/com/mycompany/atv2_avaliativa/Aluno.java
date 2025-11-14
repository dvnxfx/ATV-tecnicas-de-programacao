/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atv2_avaliativa;

/**
 *
 * @author fatec-dsm2
 */
public class Aluno {
    //Atributos
    private String nome; 
    private double notas[] = new double[3];
    private double media;
    
    // GETTERS E SETTERS
    public String getNome(){ 
        return nome;
    }
    
    public double getNota(int id){ 
        return notas[id];
    }
    
    public double getMedia(){ 
        return media;
    }
    
    public void setNome(String nome){ 
        this.nome = nome;
    }
    
    public void setNota(double nota, int id){ 
        this.notas[id] = nota;
    }
    
    // Métodos 
    public double calcularMedia(){ 
       
        media = (getNota(0) + getNota(1) + getNota(2)) / 3.0;
        return media;
    }
}