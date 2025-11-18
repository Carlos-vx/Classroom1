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
public class Exercicio3 {
    public static void main(String [] args ) {
        
        //Variavel
        float num;
        float num1;
        
        //Sistema
        Scanner divisao = new Scanner (System.in);
        
        System.out.println ("Digite o primeiro numero : ");
       num = divisao.nextFloat();
       divisao.nextLine ();
       
       System.out.println ("Digite o segundo numero : ");
       num1 = divisao.nextFloat();
       divisao.nextLine ();
       
       System.out.println("Sua divisao deu : " + (num / num1));
        
        
    }
    
}
