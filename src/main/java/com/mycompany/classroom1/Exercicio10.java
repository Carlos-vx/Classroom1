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
public class Exercicio10 {
    public static void main (String [] args) {
        
        //Variaveis
        int lado1;
        int lado2;
        Scanner resultado = new Scanner (System.in);
        
        //Sistema
        System.out.println ("Digite o lado 1 do quadrado : ");
        lado1 = resultado.nextInt ();
        resultado.nextLine ();
        
        System.out.println ("Digite o lado 2 do quadrado : ");
        lado2 = resultado.nextInt ();
        resultado.nextLine ();
        
        int area = (lado1 * lado2);
        
        //Resultado
        System.out.println ("A area do quadrado é : " + area);
        
    }
    
}
