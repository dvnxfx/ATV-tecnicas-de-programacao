/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atv2_avaliativa;
import javax.swing.JOptionPane;
/**
 *
 * @author fatec-dsm2
 */
public class main {

    public static void main(String[] args) {
        // Instanciando a classe 
        Aluno registro = new Aluno(); 

        // Cadastrando o nome do aluno
        String nome = JOptionPane.showInputDialog("Bem vindo ao sistema de notas \n\n\nDigite o nome completo do aluno");
        registro.setNome(nome); 

        // Cadastrando as notas dos alunos
        for(int i = 0; i < 3; i++){
           
            String notas = JOptionPane.showInputDialog("Digite a " + (i + 1) + " nota do aluno " + registro.getNome()); 
            double notasParseDouble = Double.parseDouble(notas); 

            registro.setNota(notasParseDouble, i); 
        }
        
        double mediaFinal = registro.calcularMedia();
        
        String message;
        if(mediaFinal < 6){
            message = "reprovado";
        }
        else if(mediaFinal >= 6 && mediaFinal <= 9){
            message = "aprovado";
        }
        else{ 
            message = "aprovado com otimo aproveitamento";
        } 
        
        JOptionPane.showMessageDialog(null, 
            "O aluno " + registro.getNome() + 
            " foi " + message + 
            "\n nota 1: " + registro.getNota(0) + 
            "\n nota 2: " + registro.getNota(1) + 
            "\n nota 3: " + registro.getNota(2) + 
            "\n Média Final: " + String.format("%.2f", mediaFinal)
        );
    }
}