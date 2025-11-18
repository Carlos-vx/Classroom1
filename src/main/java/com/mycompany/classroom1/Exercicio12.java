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
public class Exercicio12 {
    public static void main (String [] args) {
        
        float salarioMinimo;
        float salarioF;
        Scanner resultado = new Scanner (System.in);
        
        //Sistema
        System.out.println ("Digite o valor do salario minimo atual : ");
        salarioMinimo = resultado.nextFloat ();
        resultado.nextLine ();
        
        System.out.println ("Digite o salario do funcionario : ");
        salarioF = resultado.nextFloat ();
        resultado.nextLine ();
        
        float abacaxi = (salarioF/salarioMinimo); 
        
        //Resultado
        System.out.println ("A quantidade de salario minimos do funcionario é : " + abacaxi );
        
    }
    
}
