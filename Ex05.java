package tratamentoExcecao;

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        int qtdeAcerto, totalAlunos = 0, somaAcertos = 0;
        String resp;
        String continua = "S";

        try {

            while (continua.equalsIgnoreCase("S")) {

                System.out.println("Informe o Gabarito");
                qtdeAcerto = 0;

                System.out.print("Informe a questão 1: ");
                resp = ler.next();

                if (resp.equals("A")) {
                    qtdeAcerto++;
                }

                System.out.print("Informe a questão 2: ");
                resp = ler.next();

                if (resp.equals("B")) {
                    qtdeAcerto++;
                }

                System.out.print("Informe a questão 3: ");
                resp = ler.next();

                if (resp.equals("C")) {
                    qtdeAcerto++;
                }

                somaAcertos += qtdeAcerto;
                totalAlunos++;

                System.out.println("Total de acertos: " + somaAcertos);
                System.out.println("Total de alunos: " + totalAlunos);

                System.out.print("Deseja continuar? S ou N: ");
                continua = ler.next();

            }

        } catch (Exception erro ) {

            System.out.println("Ocorreu um erro: ");
        }

        }
    }