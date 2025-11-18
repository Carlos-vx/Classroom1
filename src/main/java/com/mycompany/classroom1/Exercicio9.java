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
public class Exercicio9 {
    public static void main (String [] args) {
        
        int baseMenor;
        int baseMaior;
        int altura;
        Scanner resultado = new Scanner (System.in);
        
        //Sistema
        System.out.println ("Digite a base menor do trapezio : ");
        baseMenor = resultado.nextInt ();
        resultado.nextLine ();
        
        System.out.println ("Digie a base maior do trapezio : ");
        baseMaior = resultado.nextInt ();
        resultado.nextLine ();
        
        System.out.println ("Digite a altura do trapezio : ");
        altura = resultado.nextInt ();
        resultado.nextLine ();
        
        int area = ((baseMaior + baseMenor) * altura) /2;
        
        
        //Resultado
        System.out.println ("A area do trapezio é : " + area);
                
        
    }
    
}
