package lucashenrique;

public class LHR28 {

	public static void main(String[] args) {
		System.out.println("***********************************************");
        System.out.println("* Aluno: Lucas Henrique Rabelo - RA: 0023598  *");
        System.out.println("* Classe: LHR28 - Soma dos pares (1 a 100)    *");
        System.out.println("***********************************************");

        int i = 1;
        int soma = 0;

        while (i <= 100) {
            if (i % 2 == 0) {
                soma += i;
            }
            i++;
        }

        System.out.println("Soma dos números pares entre 1 e 100: " + soma);

	}

}
