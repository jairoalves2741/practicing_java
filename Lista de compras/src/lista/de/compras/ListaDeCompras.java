/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lista.de.compras;

import java.util.Scanner;

/**
 *
 * @author Jairo
 */
public class ListaDeCompras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] item = new String[4];

        for (int i = 0; i < item.length; i++) {
            System.out.println("Digite o item da lista, de posicao : " + i);
            item[i] = sc.nextLine();
        }

        System.out.println("Sua lista de itens: ");
        for (int i = 0; i < item.length; i++) {
            System.out.println(i + " - " + item[i]);
        }
    }

}
