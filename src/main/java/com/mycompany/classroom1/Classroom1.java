/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.classroom1;

import java.util.Scanner;

/**
 *
 * @author CARLOSDANIELCAMPOSSI
 */
public class Classroom1 {

    public static void main(String[] args) {
        
        //Variaveis
        int num;
        int num1;
        int num2;
        Scanner numero = new Scanner (System.in);
        
        //Sistema
        System.out.println ("Digite o primeiro numero : ");
        num = numero.nextInt();
        numero.nextLine ();
        
        System.out.println ("Digite o segundo numero : ");
        num1 = numero.nextInt ();
        numero.nextLine ();
        
        System.out.println ("Digite o terceiro numero : ");
        num2 = numero.nextInt ();
        numero.nextLine ();
        
        System.out.println("O resultado da multiplicação é : " + (num * num1 * num2));
       
      
    }
}
