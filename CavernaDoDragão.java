package WhileDoo;

import java.util.Random;
import java.util.Scanner;

public class CavernaDoDragão {

	public static void main(String[] args) {

		int decisao, tesouro, pontos = 0;
		Scanner ippo = new Scanner(System.in);
		Random aoki = new Random();
		tesouro = aoki.nextInt(3) + 1;

		System.out.println(
				"Você entrou em uma caverna, após entrar você se depara com três caminhos, no qual dois se encontram dragões, e em um uma sala do Tesouro.");
		System.out.println("Qual caminho você escolhe? ( 1 - Direita, 2 - Frente, 3 - Esquerda)");
		decisao = ippo.nextInt();

		while (tesouro == decisao && decisao != 0 && decisao <= 3 && decisao > 0) {
			System.out.println("Você encontrou o tesouro e ganhou 1 ponto, prossiga:");
			pontos++;
			decisao = ippo.nextInt();
			tesouro = aoki.nextInt(3) + 1;

		}
		System.out.println("Você foi morto por um dragão, sua pontuação foi: " + pontos);
		ippo.close();
	}
}
