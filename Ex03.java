package tratamentoExcecao;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double x = 0;

        try {
            System.out.print("Digite uma nota: ");
            x = ler.nextDouble();
        } catch (Exception erro) {
            System.out.println("Informe somente números de 0 até 10");
        }

            if (x >= 6)
                System.out.println("Voce esta aprovado");

            else if (x < 6 && x >= 4)
                System.out.println("Exame");
            else
                System.out.println("Reprovado");

        ler.close();
    }
}