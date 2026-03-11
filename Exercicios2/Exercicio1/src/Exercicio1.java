// Exercicio 1: Thiago Barbosa De Oliveira
import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        double numero = entrada.nextDouble();

        if (numero > 20) {
            double metade = numero / 2;
            System.out.println("Metade do numero é " + metade);
        } else {
            System.out.println("Seu numero é " + numero);
        }

        entrada.close();
    }
}