// Exercicio 3: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        int num1, num2;
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite o primeiro numero: ");
        num1 = entrada.nextInt();
        System.out.print("Digite o segundo numero: ");
        num2 = entrada.nextInt();

        if (num1 == num2) {
            System.out.println("Números iguais");
        } else {
            if (num1 > num2) {
                int resultado = num1 - num2;
                System.out.println("A diferença do maior pro menor é: " + resultado);
            } else {
                int resultado = num2 - num1;
                System.out.println("A diferença do maior pro menor é: " + resultado);
            }
        }
    }
 }