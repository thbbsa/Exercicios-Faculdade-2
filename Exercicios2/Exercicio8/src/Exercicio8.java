import java.util.Scanner;
// Exercicio 8: Thiago Barbosa De Oliveira

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite sua senha: ");
        String senha = entrada.next();

        if (senha.equals("R10p5")) {
            System.out.println("acesso concedido");
        } else {
            System.out.println("acesso negado");
        }

        entrada.close();
    }
}