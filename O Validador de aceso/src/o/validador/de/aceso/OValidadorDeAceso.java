/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package o.validador.de.aceso;

import java.util.Scanner;

/**
 *
 * @author Jairo
 */
public class OValidadorDeAceso {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean continuar = true;

        String senhaCorreta = "java123";
        String senha = "";
        int tentativas = 0;
        int TentativasMax = 3;

        while (continuar) {
            System.out.println("Digite a senha correta: ");

            senha = sc.nextLine();

            if (!senha.equalsIgnoreCase(senhaCorreta)) {
                tentativas++;

                if (tentativas == 3) {
                    System.out.println("Acesso bloqueado.");

                    break;
                } else {
                    System.out.println("Senha incorreta! Tentativas restantes:  " + (TentativasMax - tentativas));
                }

            } else {
                System.out.println("Acesso concedido!");
                break;
            }
        }
    }

}
