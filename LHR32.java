package lucashenrique;

import java.util.Scanner;

public class LHR32 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR32 - Tabuada (Do While)          *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número: ");
	        int num = sc.nextInt();

	        int i = 1;
	        do {
	            System.out.println(num + " x " + i + " = " + (num * i));
	            i++;
	        } while (i <= 10);

	        sc.close();

	}

}
