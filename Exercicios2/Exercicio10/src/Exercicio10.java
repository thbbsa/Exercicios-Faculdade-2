// Exercicio 10: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        int num1, num2, num3;
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        num1 = entrada.nextInt();

        System.out.print("Digite o segundo número: ");
        num2 = entrada.nextInt();

        System.out.print("Digite o terceiro número: ");
        num3 = entrada.nextInt();

        if (num1 == num2 && num1 == num3) {
            System.out.println("Os três números são iguais.");
        } else {
            if (num1 >= num2 && num1 >= num3) {
                System.out.println("O maior número é: " + num1);
            }
            else if (num2 >= num1 && num2 >= num3) {
                System.out.println("O maior número é: " + num2);
            }
            else {
                System.out.println("O maior número é: " + num3);
            }
        }

        entrada.close();
    }
}