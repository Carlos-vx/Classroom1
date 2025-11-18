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
public class Exercicio14 {
    public static void main (String [] args) {
        
        int anoN;
        int anoA;
        Scanner idade = new Scanner (System.in);
        
        //Sistema
        System.out.println ("Digite o ano que você nasceu : ");
        anoN = idade.nextInt ();
        idade.nextLine ();
        
        System.out.println ("Digite o ano atual : ");
        anoA = idade.nextInt ();
        idade.nextLine ();
        
        int idadeA = (anoA - anoN);
        int meses = (idadeA * 12);
        
        
        
        
        
        
    }
    
}
