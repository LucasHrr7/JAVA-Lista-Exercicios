package lucashenrique;

import java.util.Scanner;

public class LHR37 {

	public static void main(String[] args) {
		
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR37 - Soma até múltiplo de 10     *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        int soma = 0, num;

	        do {
	            System.out.print("Digite um número: ");
	            num = sc.nextInt();
	            soma += num;
	        } while (num % 10 != 0);

	        System.out.println("Soma total: " + soma);
	        sc.close();

	}

}
