package lucashenrique;

public class LHR05 {

	public static void main(String[] args) {
		 System.out.println("***********************************************");
	        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
	        System.out.println("* Classe: LHR05 - Notas e aprovação           *");
	        System.out.println("***********************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite a primeira nota: ");
	        double n1 = sc.nextDouble();
	        System.out.print("Digite a segunda nota: ");
	        double n2 = sc.nextDouble();

	        double media = (n1 + n2) / 2;
	        System.out.println("Média: " + media);

	        if (media >= 7) {
	            System.out.println("Aprovado!");
	        } else if (media >= 5) {
	            System.out.println("Recuperação.");
	        } else {
	            System.out.println("Reprovado.");
	        }

	        sc.close();

	}

}
