/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package o.caixa.eletrônico;

import java.util.Scanner;

/**
 *
 * @author Jairo
 */
public class OCaixaEletrônico {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("----------- Caixa Eletronico ----------");
        boolean continuar = true;

        double saldo = 0;

        while (continuar) {
            System.out.println("Digite a opcao desejada: ");
            System.out.println("1- Ver Saldo");
            System.out.println("2- Depositar");
            System.out.println("3- Sacer");
            System.out.println("4- Sair");
            int opcao = sc.nextInt();

            if (opcao == 4) {
                System.out.println("Saindo...");
                continuar = false;
            } else {

                switch (opcao) {
                    case 1 ->
                        System.out.println("Seu saldo e de R$ " + saldo);
                    case 2 -> {
                        System.out.println("Seu saldo e de R$ " + saldo);
                        System.out.println("Valor a depositar R$ ");
                        double depositar = sc.nextDouble();
                        System.out.println("Voce depositou R$ " + depositar);
                        saldo = saldo + depositar;

                    }
                    case 3 -> {
                        System.out.println("Saldo atual: R$ " + saldo);
                        System.out.print("Valor a sacar: R$ ");
                        double sacar = sc.nextDouble();

                        if (sacar > saldo) {
                            System.out.println("ERRO: Saldo insuficiente para realizar a operacao!");
                        } else if (sacar <= 0) {
                            System.out.println("ERRO: Valor de saque invalido!");
                        } else {
                            saldo = saldo - sacar;
                            System.out.println("Saque de R$ " + sacar + " realizado com sucesso!");
                        }
                    }
                }

            }
        }

    }

}
