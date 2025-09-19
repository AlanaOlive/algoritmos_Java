/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package aula01exemplo01;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Aula01Exemplo01 {

  
    @SuppressWarnings("empty-statement")
    public static void main(String[] args) {
       Scanner ler  =new Scanner(System.in);
       System.out.println("Sistema de cadastro");
       //declarar variaveis
       int idade = 0;
       float altura = 0f;
       char sexo = ' ';
       String nomeCompleto = "";
       float peso = 0f;
       String CPF = " ";
       String profissao = "";
       float salario = 0;
       String dataDeAdimissao = " ";
       int diaDeNascimento = 0;
       String mesDeNascimento = " ";
       String endereco = " ";
      
       //mensagens ao usuario
   System.out.println("Qual seu nome ?");
       nomeCompleto = ler.nextLine();
   System.out.println("Qual a sua idade ?");
        idade = ler.nextInt();
    System.out.println("Informe sua altura");
        altura = ler.nextFloat();
    System.out.println("Informe seu peso :");
        peso = ler.nextFloat();
    System.out.println("Informe seu sexo F u M");
       sexo = ler.next().charAt(0);
   System.out.println("Informe o dia em que voce nasceu :");
       diaDeNascimento = ler.nextInt();
   System.out.println("Informe o mes de seu nascimento :");
       mesDeNascimento = ler.next();
   System.out.println("Informe seu CPF :");
       CPF = ler.next();
   System.out.println("Informe sua profissao :");
       profissao = ler.next();
   System.out.println("Informe seu salario :");
       salario = ler.nextFloat();
   System.out.println("Informe a data de sua admissao :");
       dataDeAdimissao = ler.next();       
   System.out.println("Informe seu endereco :");
       endereco = ler.nextLine();
   
        //imprimir resultado
    System.out.println("Seu nome :"+nomeCompleto);
    System.out.println("Idade "+idade);
    System.out.println("Altura :"+altura);
    System.out.println("Sexo :"+sexo);
    System.out.println("Dia de nascimento :"+diaDeNascimento);
    System.out.println("Mes de nascimento :"+mesDeNascimento);
    System.out.println("CPF :"+CPF);
    System.out.println("Profissao :"+profissao);
    System.out.println("Salario :"+salario);
    System.out.println("Data de admissao :"+dataDeAdimissao);
    System.out.println("Endereco"+endereco);
        
    }
    
}
