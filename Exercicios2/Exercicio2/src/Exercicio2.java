// Exercicio 2: Thiago Barbosa De Oliveira
import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        int idade;
        Scanner leitura = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        idade = leitura.nextInt();

        if (idade >= 18) {
            System.out.print("Maior de idade");
        } else {
            System.out.println("Menor de idade");
        }

        leitura.close();
    }
}