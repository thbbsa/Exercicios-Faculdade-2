// Exercicio 6: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        double altura;
        String sexo;

        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite sua altura em cm (ex: 175): ");
        altura = Double.parseDouble(entrada.next().replace("," , "."));
        System.out.print("Digite o seu sexo (masculino/feminino): ");
        sexo = entrada.next();

        double pesoIdeal;

        if (sexo.equalsIgnoreCase("masculino")) {
            pesoIdeal = 52 + (0.75 * (altura - 152.4));
            System.out.printf("Seu peso ideal masculino é: %.2f kg%n", pesoIdeal);
        } else if (sexo.equalsIgnoreCase("feminino")) {
            pesoIdeal = 52 + (0.67 * (altura - 152.4));
            System.out.printf("Seu peso ideal feminino é: %.2f kg%n", pesoIdeal);
        } else {
            System.out.println("Sexo não reconhecido. Por favor, digite 'masculino' ou 'feminino'.");
        }

        entrada.close();
    }
}