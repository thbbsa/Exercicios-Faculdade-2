// Exercicio 9: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        double salarioBruto, prestacao;
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite seu salario: ");
        salarioBruto = entrada.nextDouble();
        System.out.print("Digite sua prestação: ");
        prestacao = entrada.nextDouble();

        double valorMaximoPrestacao = salarioBruto * 0.3;

        if (prestacao > valorMaximoPrestacao) {
            System.out.println("Empréstimo não pode ser concedido");
        } else {
            System.out.println("Empréstimo pode ser concedido");
        }

        entrada.close();
    }
}