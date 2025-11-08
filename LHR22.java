package lucashenrique;

import java.util.Scanner;

public class LHR22 {

	public static void main(String[] args) {
		  System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR22 - Soma até digitar zero       *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        int num;
	        int soma = 0;

	        System.out.print("Digite um número (0 para sair): ");
	        num = sc.nextInt();

	        while (num != 0) {
	            soma += num;
	            System.out.print("Digite outro número (0 para sair): ");
	            num = sc.nextInt();
	        }

	        System.out.println("Soma total: " + soma);
	        sc.close();

	}

}
