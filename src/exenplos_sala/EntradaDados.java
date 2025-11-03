package exenplos_sala;

import java.util.Scanner;

public class EntradaDados {
    public static void main(String[]args){
        System.out.println("\n===Entrada de Dados===");

        Scanner sc =new Scanner(System.in);

        System.out.print("Digite seu Nome: ");
        String usuario = sc.nextLine();

        System.out.print("Digite sua idade: ");
        int idadeUsuario = sc.nextInt();

        System.out.println("ola, " + usuario +" voce tem " + idadeUsuario +" anos.");
        sc.close();
    }
}
