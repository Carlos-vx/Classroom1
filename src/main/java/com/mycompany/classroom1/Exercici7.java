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
public class Exercici7 {
    public static void main (String [] args ) {
        
        float peso;
        float engordar = (float) ((float) 15.0/100.0);
        float emagrecer = (float) ((float) 20.0/100.0);
        Scanner resultado = new Scanner (System.in);
        
        //Sistema
        System.out.println ("Digite seu Peso Atual : ");
        peso = resultado.nextFloat ();
        resultado.nextLine ();
        
        float pesoE = peso * engordar;
        float pesoEm = peso * emagrecer;
        
        //Resultado final
        System.out.println ("O Seu peso Atual é : " + peso);
        System.out.println ("Esse é o seu peso se engordar 15% : " + (peso + pesoE));
        System.out.println ("Esse é o seu peso se emagrecer 20 % : " + (peso - pesoEm));
        
    }
    
}
