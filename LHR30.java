package lucashenrique;

import java.util.Scanner;

public class LHR30 {

	public static void main(String[] args) {
		  System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR30 - Menu simples                *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        int opcao = 0;

	        while (opcao != 3) {
	            System.out.println("\n--- MENU ---");
	            System.out.println("1 - Dizer Olá");
	            System.out.println("2 - Mostrar número aleatório");
	            System.out.println("3 - Sair");
	            System.out.print("Escolha uma opção: ");
	            opcao = sc.nextInt();

	            if (opcao == 1) {
	                System.out.println("Olá, Lucas!");
	            } else if (opcao == 2) {
	                System.out.println("Número aleatório: " + (int)(Math.random() * 100));
	            } else if (opcao == 3) {
	                System.out.println("Saindo... até mais!");
	            } else {
	                System.out.println("Opção inválida!");
	            }
	        }

	        sc.close();

	}

}
