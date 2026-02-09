/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package o.pdv.ponto.de.venda.inteligente;

import java.util.Scanner;

/**
 *
 * @author Jairo
 */
public class OPDVPontoDeVendaInteligente {

    /**
     * @param args the command line arguments
     *
     * O Cenário: Você vai criar um programa para uma loja. O programa deve ler
     * o preço de vários produtos e, no final, aplicar um desconto ou juros
     * dependendo da forma de pagamento.
     *
     * O que o programa deve fazer:
     *
     * Perguntar quantos produtos o cliente comprou.
     *
     * Usar um for para ler o preço de cada um desses produtos.
     *
     * Somar esses preços em uma variável totalBruto.
     *
     * Após o laço, mostrar o total e perguntar a forma de pagamento:
     *
     * 1 - À Vista (Pix/Dinheiro): 10% de desconto.
     *
     * 2 - Parcelado: Preço normal, mas você deve mostrar o valor de cada
     * parcela (use o que aprendeu no exercício anterior).
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos produtos foram comprados ? ");
        int produtos = sc.nextInt();

        System.out.println("Logo abaixo digite o valor de cada produto");
        double totalBruto = 0;
        for (int i = 1; i <= produtos; i++) {

            System.out.print("Produto " + i + " : ");
            double valor = sc.nextDouble();
            totalBruto = totalBruto + valor;
        }
        System.out.println("Valor de Compra: " + totalBruto);
        System.out.println("--------------------------------------------------------------------------------------------------");

        boolean continuar = true;
        while (continuar) {
            System.out.println("Forma de pagamento: ");
            System.out.println("1 - A vista (Pix/Dinheiro) - 10% de desconto");
            System.out.println("2 - Credito parcelado");
            int pagamento = sc.nextInt();

            if (pagamento < 1 || pagamento > 2) {
                System.out.println("ERRO! Escolha apenas uma das duas opcoes para pagamento");
            } else {
                System.out.println("--------------------------------------------------------------------------------------------------");
                if (pagamento == 1) {
                    double desconto = totalBruto * 0.1;
                    System.out.println("Valor de compra: R$ " + totalBruto);
                    System.out.println("Deconto de 10% na compra : R$ " + desconto);
                    System.out.println("Valor Final: R$ " + (totalBruto - desconto));
                    System.out.println("Obrigado!");
                    break;
                } else {
                    System.out.println("Valor de compra: R$ " + totalBruto);
                    System.out.println("Voce deseja parcelar em quantas vezes?");
                    int parcela = sc.nextInt();
                    for (int i = 1; i <= parcela; i++) {
                        System.out.println("Parcela " + i + " R$ " + (totalBruto / parcela));
                    }

                    System.out.println("Obrigado!");
                    break;
                }
            }

        }

    }

}
