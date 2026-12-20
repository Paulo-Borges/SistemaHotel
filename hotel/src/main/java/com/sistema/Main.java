package com.sistema;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean parar = true;


        while (parar) {
           System.out.println("=========================="); 
           System.out.println("     SISTEMA DE HOTEL     "); 
           System.out.println("==========================");
           
           System.out.println("[1] - Cadastrar Quarto"); 
           System.out.println("[2] - Listar Quarto"); 
           System.out.println("[3] - Reservar Quarto"); 
           System.out.println("[4] - Cancelar Quarto"); 
           System.out.println("[0] - Sair"); 

           int opcao = scanner.nextInt();

           switch (opcao) {
            case 0:
                System.out.println("Programa Finalizado..."); 
                parar = false;
                break;
           
           }
           

        }
        
    }
}