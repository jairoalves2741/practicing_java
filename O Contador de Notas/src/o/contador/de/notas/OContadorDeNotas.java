/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package o.contador.de.notas;

import java.util.Scanner;

/**
 *
 * @author Jairo
 */
public class OContadorDeNotas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double soma = 0;
        System.out.println("Digite suas notas logo abaixo e quando quiser ver a media digite '001'. ");

        boolean continuar = true;
        while (continuar) {
            for (int i = 0; i >= 0; i++) {
                System.out.println("Digite a " + i + " nota: ");
                double nota = sc.nextDouble();

                continuar = true;
                if (nota == 001) {
                    System.out.println("---------- Media de notas ----------");
                    System.out.println(nota / i);
                }
            }

        }

    }

}
