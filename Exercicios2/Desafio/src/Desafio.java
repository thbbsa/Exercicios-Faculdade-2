// Desafio: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        int idade;
        String nacionalidade;
        boolean tituloEleitoral;

        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        idade = entrada.nextInt();
        System.out.print("Digite sua nacionalidade: ");
        nacionalidade = entrada.next();
        System.out.print("Digite true or false se possui titulo: ");
        tituloEleitoral = entrada.nextBoolean();

        if (!nacionalidade.equals("brasileiro")) {
            System.out.println("Não pode votar!");
        } else {
            if (idade < 16) {
                System.out.println("Não pode votar!");
            } else {
                if (!tituloEleitoral) {
                    System.out.println("Não pode votar!");
                } else {
                    System.out.println("Apto a votar!");
                }
            }
        }

        entrada.close();
    }
}