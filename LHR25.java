package lucashenrique;

import java.util.Scanner;

public class LHR25 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR25 - Tabuada com while           *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número para ver sua tabuada: ");
	        int num = sc.nextInt();
	        int i = 1;

	        while (i <= 10) {
	            System.out.println(num + " x " + i + " = " + (num * i));
	            i++;
	        }

	        sc.close();

	}

}
