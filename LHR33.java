package lucashenrique;

import java.util.Scanner;

public class LHR33 {

	public static void main(String[] args) {
		System.out.println("***********************************************");
        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
        System.out.println("* Classe: LHR33 - Menu com opção de sair      *");
        System.out.println("***********************************************");

        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Você escolheu a mensagem!");
            } else if (opcao != 2) {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 2);

        System.out.println("Programa encerrado.");
        sc.close();
	}

}
