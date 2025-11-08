package lucashenrique;

import java.util.Scanner;

public class LHR07 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR07 - Triângulo válido            *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Lado A: ");
	        int a = sc.nextInt();
	        System.out.print("Lado B: ");
	        int b = sc.nextInt();
	        System.out.print("Lado C: ");
	        int c = sc.nextInt();

	        if (a + b > c && a + c > b && b + c > a) {
	            System.out.println("Forma um triângulo válido!");
	        } else {
	            System.out.println("Não forma um triângulo.");
	        }

	        sc.close();

	}

}
