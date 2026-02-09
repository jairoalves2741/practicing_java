/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculo.com.juros;

import java.util.Scanner;

/**
 *
 * @author Jairo
 */
public class CalculoComJuros {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Investimento Inicial: R$");
        double investimento = sc.nextDouble();

        System.out.println("Taxa de Juros Mensal: ");
        double taxa = sc.nextDouble();

        System.out.println("Qauntidade de meses de investimento: ");
        int meses = sc.nextInt();

        double porcentagemTaxa = taxa / 100;

        double saldo = investimento;

        for (int i = 1; i <= meses; i++) {
            saldo = saldo + (saldo * porcentagemTaxa);
            System.out.printf("Mes %d saldo de: R$ %.2f %n", i, saldo);

        }

    }

}
