/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classroom1;

import java.util.Scanner;

/**
 *
 * @author CARLOSDANIELCAMPOSSI
 */
public class Exercicio4 {
    public static void main ( String [] args) {
        
        //Variaveis
        float nota1;
        float nota2;
        float peso1 = 2;
        float peso2 = 3;
        float soma = peso1 + peso2;
        
        Scanner media = new Scanner (System.in);
        
        //Sistema
        System.out.println ("Digite a primeira nota ; ");
        nota1 = media.nextFloat ();
        media.nextLine ();
        
        System.out.println ("Digite a segunda nota : ");
        nota2 = media.nextFloat ();
        media.nextLine ();
        
        //Resultado
        
        System.out.println ("O Resultado da media ponderada é : " + (nota1 * peso1) + (nota2 * peso2)/soma );
        
    }
    
}
