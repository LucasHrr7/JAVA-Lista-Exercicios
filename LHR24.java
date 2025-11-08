package lucashenrique;

import java.util.Scanner;

public class LHR24 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR24 - Número positivo             *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        int num;

	        do {
	            System.out.print("Digite um número positivo: ");
	            num = sc.nextInt();
	        } while (num <= 0);

	        System.out.println("Número positivo informado: " + num);
	        sc.close();
	}

}
