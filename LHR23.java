package lucashenrique;

import java.util.Scanner;

public class LHR23 {

	public static void main(String[] args) {
		   System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR23 - Senha correta               *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        final String senhaCorreta = "1234";
	        String senha = "";

	        while (!senha.equals(senhaCorreta)) {
	            System.out.print("Digite a senha: ");
	            senha = sc.nextLine();

	            if (!senha.equals(senhaCorreta)) {
	                System.out.println("Senha incorreta! Tente novamente.");
	            }
	        }

	        System.out.println("Acesso permitido!");
	        sc.close();
	}

}
