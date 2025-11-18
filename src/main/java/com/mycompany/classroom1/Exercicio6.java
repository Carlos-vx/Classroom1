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
public class Exercicio6 {
    public static void main (String [] args) {
        
        //variaveis
        float salario;
        float vendas;
        float comissao = (float) ((float) 4.0/100.0);
        Scanner resultado = new Scanner (System.in);
        
        //sistema
        System.out.println ("Digite o seu salario : ");
        salario = resultado.nextFloat ();
        resultado.nextLine ();
        
        System.out.println ("Digite o valor da suas vendas : ");
        vendas = resultado.nextFloat ();
        resultado.nextLine ();
        
        float comissaoFinal = vendas * comissao;
        float salarioFinal = comissaoFinal + salario;
        
        //Resultado
        System.out.println ("O valor da sua comissão é : " + comissaoFinal);
        System.out.println ("O valor final do seu salario é : " + salarioFinal);
        
    }
    
}
