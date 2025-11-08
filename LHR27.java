package lucashenrique;

import java.util.Scanner;

public class LHR27 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR27 - Contar números ímpares      *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        int i = 1, contImpares = 0;

	        while (i <= 10) {
	            System.out.print("Digite o " + i + "º número: ");
	            int num = sc.nextInt();
	            if (num % 2 != 0) {
	                contImpares++;
	            }
	            i++;
	        }

	        System.out.println("Quantidade de números ímpares: " + contImpares);
	        sc.close();

	}

}
