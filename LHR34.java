package lucashenrique;

import java.util.Scanner;

public class LHR34 {

	public static void main(String[] args) {
		System.out.println("***********************************************");
        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
        System.out.println("* Classe: LHR34 - Pedir senha até acertar     *");
        System.out.println("***********************************************");

        Scanner sc = new Scanner(System.in);
        int senha;

        do {
            System.out.print("Digite a senha: ");
            senha = sc.nextInt();
        } while (senha != 1111);

        System.out.println("Acesso liberado!");
        sc.close();

	}

}
