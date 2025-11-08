package lucashenrique;

import java.util.Scanner;

public class LHR10 {

	public static void main(String[] args) {
		  System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR10 - Ano bissexto                *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um ano: ");
	        int ano = sc.nextInt();

	        if ((ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0) {
	            System.out.println(ano + " é bissexto.");
	        } else {
	            System.out.println(ano + " não é bissexto.");
	        }

	        sc.close();

	}

}
