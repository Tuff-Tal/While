package WhileDoo;

import java.util.Random;
import java.util.Scanner;

public class NumeroSecreto {

	public static void main(String[] args) {

		int num, num2, tentativas = 0;

		Scanner ippo = new Scanner(System.in);

		Random aoki = new Random();
		num = aoki.nextInt(100) + 1;

		System.out.println("Que os jogos comecem! O número secreto você deve adivinhar: " + num);
		num2 = ippo.nextInt();

		while (num2 > num) {
			System.out.println("O número escolhido é maior, tente novamente:");
			tentativas++;
			num2 = ippo.nextInt();
		}
		while (num2 < num) {
			System.out.println("O número escolhido é menor, tente novamente:");
			tentativas++;
			num2 = ippo.nextInt();
			
		}
		if (num == num2) {
			System.out.println("Você adivinhou, O número secreto era: " + num);
			System.out.println("Número de tentativas: " + tentativas);
			ippo.close();
		}
	}
}
