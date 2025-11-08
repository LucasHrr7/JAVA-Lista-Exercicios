package lucashenrique;

import java.util.Scanner;

public class LHR20 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR20 - Sequência de Fibonacci      *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite o número de termos da sequência: ");
	        int n = sc.nextInt();

	        int a = 0, b = 1;
	        System.out.print("Sequência de Fibonacci: ");

	        for (int i = 1; i <= n; i++) {
	            System.out.print(a + " ");
	            int soma = a + b;
	            a = b;
	            b = soma;
	        }

	        System.out.println();
	        sc.close();
	}

}
