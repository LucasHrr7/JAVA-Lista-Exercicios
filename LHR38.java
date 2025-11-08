package lucashenrique;

import java.util.Scanner;

public class LHR38 {

	public static void main(String[] args) {
		System.out.println("***********************************************");
        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
        System.out.println("* Classe: LHR38 - Confirmar saída com 's'     *");
        System.out.println("***********************************************");

        Scanner sc = new Scanner(System.in);
        char resposta;

        do {
            System.out.print("Deseja sair? (s/n): ");
            resposta = sc.next().toLowerCase().charAt(0);
        } while (resposta != 's');

        System.out.println("Programa encerrado!");
        sc.close();
	}

}
