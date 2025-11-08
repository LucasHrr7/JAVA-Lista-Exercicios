package lucashenrique;

import java.util.Scanner;

public class LHR08 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR08 - Login simples               *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);

	        String usuarioCerto = "admin";
	        String senhaCerta = "1234";

	        System.out.print("Usuário: ");
	        String usuario = sc.next();
	        System.out.print("Senha: ");
	        String senha = sc.next();

	        if (usuario.equals(usuarioCerto) && senha.equals(senhaCerta)) {
	            System.out.println("Login realizado com sucesso!");
	        } else {
	            System.out.println("Usuário ou senha incorretos.");
	        }

	        sc.close();

	}

}
