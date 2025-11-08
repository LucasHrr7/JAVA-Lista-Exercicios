package lucashenrique;

import java.util.Scanner;

public class LHR09 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR09 - Ordem crescente (3 números) *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite o primeiro número: ");
	        int a = sc.nextInt();
	        System.out.print("Digite o segundo número: ");
	        int b = sc.nextInt();
	        System.out.print("Digite o terceiro número: ");
	        int c = sc.nextInt();

	        int menor = Math.min(a, Math.min(b, c));
	        int maior = Math.max(a, Math.max(b, c));
	        int meio = a + b + c - menor - maior;

	        System.out.println("Ordem crescente: " + menor + ", " + meio + ", " + maior);

	        sc.close();

	}

}
