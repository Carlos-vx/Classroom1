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
public class Exercicio8 {
    public static void main (String [] args) {
        
        float peso;
        Scanner resultado = new Scanner (System.in);
        
        //Sistema
        System.out.println ("Digite o valor do seu peso : ");
        peso = resultado.nextFloat ();
        resultado.nextLine ();
        
        float gramas = (float) ((float)  1000.0);
        
        //Resultado 
        System.out.println ("O valor do seu peso em gramas é : " + (peso * gramas) + "g");
        
        
    }
    
}
