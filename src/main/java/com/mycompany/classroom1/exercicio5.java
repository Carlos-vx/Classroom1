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
public class exercicio5 {
    public static void main (String [] args ) {
        
        Scanner resultado = new Scanner (System.in);
        
        float produto;
        float desconto = (float) ((float) 10.0/100.0);
              
 
         //Sistema
         System.out.println ("Digite o valor do produto : ");
         produto = resultado.nextFloat ();
         resultado.nextLine ();
         
         float valorDesconto = produto * desconto;
         
         System.out.println ("O valor do produto com o desconto de 10 % foi : " + (produto - valorDesconto));
        
    }
    
}
