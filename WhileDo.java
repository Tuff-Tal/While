package WhileDoo;

import java.util.Scanner;

public class WhileDo {

	public static void main(String[] args) {

		int num;

		Scanner ippo = new Scanner(System.in);

		System.out.println("Informe um número par:");
		num = ippo.nextInt();

		while (num % 2 != 0) {
			System.out.println("Este número não é par, digite-o novamente:");
			num = ippo.nextInt();
			ippo.close();
		}
		System.out.println("O número " + num + " É par.");
	}
}