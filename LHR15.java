package lucashenrique;

import java.util.Scanner;

public class LHR15 {

	public static void main(String[] args) {
		   System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR15 - Fatorial de um número       *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número para calcular o fatorial: ");
	        int num = sc.nextInt();
	        int fatorial = 1;

	        for (int i = 1; i <= num; i++) {
	            fatorial *= i;
	        }

	        System.out.println("Fatorial de " + num + " = " + fatorial);
	        sc.close();

	}

}
