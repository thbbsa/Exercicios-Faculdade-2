// Exercicio 12: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {

        double salario, desconto, salarioFinal;
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o salário: ");
        salario = entrada.nextDouble();

        if (salario <= 600) {
            desconto = 0;
            System.out.println("Isento de desconto.");
        }
        else if (salario <= 1200) {
            desconto = salario * 0.20;
        }
        else if (salario <= 2000) {
            desconto = salario * 0.25;
        }
        else {
            desconto = salario * 0.30;
        }

        salarioFinal = salario - desconto;

        System.out.println("Valor do desconto: R$ " + desconto);
        System.out.println("Salário atualizado: R$ " + salarioFinal);

        entrada.close();
    }
}