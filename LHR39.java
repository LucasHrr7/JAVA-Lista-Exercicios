package lucashenrique;

import java.util.Scanner;

public class LHR39 {

	public static void main(String[] args) {
		  System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR39 - Validar número (1 a 5)      *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        int num;

	        do {
	            System.out.print("Digite um número entre 1 e 5: ");
	            num = sc.nextInt();
	        } while (num < 1 || num > 5);

	        System.out.println("Número aceito: " + num);
	        sc.close();

	}

}
