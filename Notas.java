package WhileDoo;

import java.util.Scanner;

public class Notas {

	public static void main(String[] args) {

		Scanner ippo = new Scanner(System.in);

		int alunos = 0,  soma = 0, prox = 0, nota = 0;
		double media = 0;
		String escolha;
		String n1 = "a", n2 = "b", n3 = "c", n4 = "d", n5 = "e", n6 = "e", n7 = "d", n8 = "c", n9 = "b", n10 = "a";

		String r1, r2, r3, r4, r5, r6, r7, r8, r9, r10;

		while (prox == 0) {
			System.out.println("Algum aluno irá utilizar o sistema? (reponda com sim ou não)");
			escolha = ippo.next();

			if (escolha.equals("não")) {
				prox = 2;

				System.out.println("A média da nota de " + alunos + " dos alunos é de: " + media);

				System.out.println("Sitema desligado.");
			}

			else if (escolha.equals("sim")) {
				prox++;

				while (prox == 1) {

					alunos++;

					System.out.println("Informe as respostas das questões da prova:");
					System.out.println("Digite a resposta da 1:");
					r1 = ippo.next();
					System.out.println("Digite a resposta da 2:");
					r2 = ippo.next();
					System.out.println("Digite a resposta da 3:");
					r3 = ippo.next();
					System.out.println("Digite a resposta da 4:");
					r4 = ippo.next();
					System.out.println("Digite a resposta da 5:");
					r5 = ippo.next();
					System.out.println("Digite a resposta da 6:");
					r6 = ippo.next();
					System.out.println("Digite a resposta da 7:");
					r7 = ippo.next();
					System.out.println("Digite a resposta da 8:");
					r8 = ippo.next();
					System.out.println("Digite a resposta da 9:");
					r9 = ippo.next();
					System.out.println("Digite a resposta da 10:");
					r10 = ippo.next();

					if (r1.equals(n1)) {
						nota++;
					}

					if (r2.equals(n2)) {
						nota++;
					}
					if (r3.equals(n3)) {
						nota++;
					}
					if (r4.equals(n4)) {
						nota++;
					}
					if (r5.equals(n5)) {
						nota++;
					}
					if (r6.equals(n6)) {
						nota++;
					}
					if (r7.equals(n7)) {
						nota++;
					}
					if (r8.equals(n8)) {
						nota++;
					}
					if (r9.equals(n9)) {
						nota++;
					}
					if (r10.equals(n10)) {
						nota++;
						soma = +nota;
					}
					prox--;
					media = soma / alunos;
				}

			} else {

				System.out.println("A média da nota de " + alunos + " dos alunos é de: " + media);
			}
		}
		ippo.close();
	}
}
