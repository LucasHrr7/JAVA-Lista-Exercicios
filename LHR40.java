package lucashenrique;

import java.util.Scanner;

public class LHR40 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR40 - Maior número até negativo   *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        int num, maior = Integer.MIN_VALUE;

	        do {
	            System.out.print("Digite um número (negativo para sair): ");
	            num = sc.nextInt();

	            if (num >= 0 && num > maior) {
	                maior = num;
	            }

	        } while (num >= 0);

	        if (maior == Integer.MIN_VALUE) {
	            System.out.println("Nenhum número positivo foi digitado.");
	        } else {
	            System.out.println("Maior número digitado: " + maior);
	        }

	        sc.close();

	}

}
