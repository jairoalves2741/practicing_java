/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package o.top.pkg5.invertido;

import java.util.Scanner;

/**
 *
 * @author Jairo
 */
public class OTop5Invertido {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] lista = new String[5];

        System.out.println("Digite os Top 5 melhores filmes de terror 2025:");

        for (int i = 0; i < lista.length; i++) {
            System.out.print((i + 1) + " - filme: ");
            lista[i] = sc.nextLine();
        }

        System.out.println("\n---------- TOP 5 INVERTIDO -----------");
        for (int i = lista.length - 1; i >= 0; i--) {
            System.out.println("Posicao " + (i + 1) + ": " + lista[i]);
        }

    }
}
