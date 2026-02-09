/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package o.contador.de.notas.pkgfor;

import java.util.Scanner;

/**
 *
 * @author Jairo
 */
public class OContadorDeNotasFOR {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean continuar = true;
        while (continuar) {
            System.out.println("Deseja fazer uma simulacao ? (SIM / NAO)");
            String pergunta = sc.nextLine();
            if (pergunta.equalsIgnoreCase("NAO")) {
                System.out.println("Obrigado!!");
                continuar = false;

            } else {
                System.out.println("Digite o valor totaL da divida: R$");
                double divida = sc.nextDouble();
                System.out.println("Quantidade de parcelas desejada: ");
                int parcela = sc.nextInt();
                sc.nextLine();

                for (int i = 1; i <= parcela; i++) {
                    System.out.println("Parcela " + i + " : R$" + (divida / parcela));
                }
            }

        }
    }
}
