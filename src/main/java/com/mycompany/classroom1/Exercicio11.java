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
public class Exercicio11 {
    public static void main (String [] args ) {
        
        int maior;
        int menor;
        Scanner resultado = new Scanner (System.in);
        
        //sistema
        System.out.println ("Digite a diagonal maior : ");
        maior = resultado.nextInt ();
        resultado.nextLine ();
        
        System.out.println ("Digite a diagonal menor : ");
        menor = resultado.nextInt();
        resultado.nextLine ();
        
       int area = ((maior * menor ) / 2);
       
       //resultado
       System.out.println ("A area do losangolo é : " + area);
       
    }
    
}
