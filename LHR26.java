package lucashenrique;

import java.util.Scanner;

public class LHR26 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR26- Número primo (while)        *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número: ");
	        int num = sc.nextInt();
	        int i = 2;
	        boolean primo = true;

	        if (num <= 1) {
	            primo = false;
	        } else {
	            while (i <= num / 2) {
	                if (num % i == 0) {
	                    primo = false;
	                    break;
	                }
	                i++;
	            }
	        }

	        if (primo) {
	            System.out.println(num + " é primo.");
	        } else {
	            System.out.println(num + " não é primo.");
	        }

	        sc.close();

	}

}
