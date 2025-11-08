package lucashenrique;

import java.util.Scanner;

public class LHR01 {

	public static void main(String[] args) {
		System.out.println("***********************************************");
        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
        System.out.println("* Classe: LHR01 - Número positivo ou negativo *");
        System.out.println("***********************************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("O número é positivo.");
        } else if (num < 0) {
            System.out.println("O número é negativo.");
        } else {
            System.out.println("O número é zero.");
        }

        sc.close();

	}

}
