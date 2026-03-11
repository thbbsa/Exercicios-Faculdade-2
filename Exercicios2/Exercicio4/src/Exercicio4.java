import java.util.Scanner;

//Exercicio 4: Thiago Barbosa De Oliveira
public class Exercicio4 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        float num1, num2;

        System.out.print("Digite um numero flutuante: ");
        num1 = Float.parseFloat(entrada.next().replace(",", "."));

        System.out.print("Digite outro numero flutuante: ");
        num2 = Float.parseFloat(entrada.next().replace(",", "."));

        if (num1 > num2) {
            System.out.println(num1 + " " + num2);
        } else {
            System.out.println(num2 + " " + num1);
        }

        entrada.close();
    }
}