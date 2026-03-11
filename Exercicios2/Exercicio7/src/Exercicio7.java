//Exercicio 7: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        double salario, anosTrabalhados;
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite o seu salario: ");
        salario = entrada.nextDouble();
        System.out.print("Digite quantos anos tem na empresa: ");
        anosTrabalhados = entrada.nextDouble();

        if (anosTrabalhados >= 5) {
            double bonus = salario * 0.20;
            double salarioFinal = salario + bonus;

            System.out.println("Seu salario com o bonus foi de " + salarioFinal);
        } else {
            double bonus = salario * 0.10;
            double salarioFinal = salario + bonus;

            System.out.println("Seu salario com o bonus foi de " + salarioFinal);
        }

        entrada.close();
    }
}