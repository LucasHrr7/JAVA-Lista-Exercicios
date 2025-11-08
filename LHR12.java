package lucashenrique;

import java.util.Scanner;

public class LHR12 {

	public static void main(String[] args) {
		System.out.println("***********************************************");
        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
        System.out.println("* Classe: LH12 - Tabuada de um número        *");
        System.out.println("***********************************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número para ver sua tabuada: ");
        int num = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }

        sc.close();
	}

}
