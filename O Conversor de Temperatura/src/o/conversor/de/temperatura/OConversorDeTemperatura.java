/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package o.conversor.de.temperatura;

import java.util.Scanner;

/**
 *
 * @author Jairo
 */
public class OConversorDeTemperatura {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean continuar = true;
        while (continuar) {

            System.out.println("------------ O Conversor de Temperatura ------------");
            System.out.print("Digite a Temperatura em C (Celsius) ou -999 para sair : ");

            double celsius = sc.nextDouble();

            if (celsius == -999) {
                continuar = false;
                System.out.println("Saindo ...");

            } else {
                if (celsius <= -89.2 || celsius >= 56.7) {
                    System.out.println("ERROR: Temperatura fisicamente impossivel");

                } else {

                    double F = (celsius * 1.8) + 32;

                    System.out.println("Conversao para F (Fahrenheit): " + F);

                    if (F <= 32) {
                        System.out.println("Nessa temperatura a agua estaria em estado solido");
                    }
                    if (F >= 212) {
                        System.out.println("Nessa temperatura a agua estaria em estado gasoso");
                    }
                    if (F > 32 && F < 212) {
                        System.out.println("Nessa temperatura a agua esta em estado liquidos");
                    }
                }

            }

        }
        sc.close();
    }

}
