package lucashenrique;

import java.util.Scanner;

public class LHR04 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR04 - Pode votar?                 *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite sua idade: ");
	        int idade = sc.nextInt();

	        if (idade < 16) {
	            System.out.println("Não pode votar.");
	        } else if (idade >= 18 && idade <= 70) {
	            System.out.println("Voto obrigatório.");
	        } else {
	            System.out.println("Voto opcional.");
	        }

	        sc.close();
	    }

	

}
