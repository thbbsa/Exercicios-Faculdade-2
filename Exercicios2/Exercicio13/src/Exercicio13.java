// Exercicio 13: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        double num1, num2, resultado;
        char operacao;

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        num1 = entrada.nextDouble();

        System.out.print("Digite o segundo número: ");
        num2 = entrada.nextDouble();

        System.out.print("Digite a operação (+, -, *, /): ");
        operacao = entrada.next().charAt(0);

        if (operacao == '+') {
            resultado = num1 + num2;
            System.out.println("Resultado: " + resultado);
        }
        else if (operacao == '-') {
            resultado = num1 - num2;
            System.out.println("Resultado: " + resultado);
        }
        else if (operacao == '*') {
            resultado = num1 * num2;
            System.out.println("Resultado: " + resultado);
        }
        else if (operacao == '/') {
            resultado = num1 / num2;
            System.out.println("Resultado: " + resultado);
        }
        else {
            System.out.println("Operação inválida.");
        }

        entrada.close();
    }
}