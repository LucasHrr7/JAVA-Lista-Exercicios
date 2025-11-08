package lucashenrique;

import java.util.Scanner;

public class LHR29 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR29 - Contar dígitos de um número *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número positivo: ");
	        int num = sc.nextInt();

	        int cont = 0;
	        while (num > 0) {
	            num /= 10;
	            cont++;
	        }

	        System.out.println("Quantidade de dígitos: " + cont);
	        sc.close();
	}

}
