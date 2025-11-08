package lucashenrique;

import java.util.Scanner;

public class LHR06 {

	public static void main(String[] args) {
		  System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR06 - Múltiplo de 3 e/ou 5        *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número: ");
	        int num = sc.nextInt();

	        if (num % 3 == 0 && num % 5 == 0) {
	            System.out.println("Múltiplo de 3 e 5.");
	        } else if (num % 3 == 0) {
	            System.out.println("Múltiplo de 3.");
	        } else if (num % 5 == 0) {
	            System.out.println("Múltiplo de 5.");
	        } else {
	            System.out.println("Não é múltiplo de 3 nem de 5.");
	        }

	        sc.close();

	}

}
