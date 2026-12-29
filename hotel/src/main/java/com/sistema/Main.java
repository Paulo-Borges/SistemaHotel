package com.sistema;

import java.util.Scanner;

public class Main {
    private static int lerNumero(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.println("Entrada invalida! Digite um numero: ");
        }
        return scanner.nextInt();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean parar = true;
        Hotel hotel = new Hotel();
        int numero;


        while (parar) {
           System.out.println("=========================="); 
           System.out.println("     SISTEMA DE HOTEL     "); 
           System.out.println("==========================");
           
           System.out.println("[1] - Cadastrar Quarto"); 
           System.out.println("[2] - Listar Quarto"); 
           System.out.println("[3] - Reservar Quarto"); 
           System.out.println("[4] - Cancelar Quarto"); 
           System.out.println("[0] - Sair"); 

           int opcao = lerNumero(scanner);

           switch (opcao) {
            case 1:
                System.out.println("Digite o Número do quarto: "); 
                numero = lerNumero(scanner);

                System.out.println("Escolha o tipo do quarto: ");
                System.out.println("[1] - simples"); 
                System.out.println("[2] - Duplo"); 
                System.out.println("[3] - luxo"); 
                
                int tipoOpcao = lerNumero(scanner);
                String tipo = "";

                if(tipoOpcao == 1) {
                    tipo = "Simples";
                } else if (tipoOpcao == 2) {
                    tipo = "Duplo";
                } else if (tipoOpcao == 3) {
                    tipo = "luxo";
                } else {
                    System.out.println("Tipo Invalido ");
                    System.out.println("Tente novamente ou cadastre se ");
                    continue;
                }

                Quarto q = new Quarto(numero, tipo);
                hotel.adicionarQuarto(q);
                
                break;
                case 2:
                    hotel.listarQuarto();
                break;
                 case 3:
                    System.out.println("Digite o numero do quarto ");
                    numero = lerNumero(scanner);

                    hotel.reservarQuarto(numero);
                break;
                case 4:
                    System.out.println("Digite o numero do quarto ");
                    numero = lerNumero(scanner);

                    hotel.cancelarReserva(numero);
                break;
            case 0:
                System.out.println("Programa Finalizado..."); 
                parar = false;
                break;
           
           }
           

        }
        
    }
}