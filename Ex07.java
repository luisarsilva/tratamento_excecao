package tratamentoExcecao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ex07 {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);
        int fat = 1, num = 0;

        try {
            System.out.print("Informe o Fatorial: ");
            num = ler.nextInt();

            if (num < 0) {
                System.out.print(" Nao existe fatorial de numero negativo!");
                System.exit(0);
            }
            for (int i = 1; i <= num; i++) {
                fat *= i;
            }
        System.out.println("O fatorial de " + num + " é: " + fat);
        ler.close();

        } catch (InputMismatchException erro) {
            System.out.println("Insira somente números");
        }

    }
}
