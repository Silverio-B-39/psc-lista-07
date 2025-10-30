package Exe1;

import java.util.ArrayList;
import java.util.Scanner;

public class TemperaturaMedia {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		ArrayList<Double> temperaturas = new ArrayList<>();

		String[] meses = { "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro",
				"Outubro", "Novembro", "Dezembro" };

		final int TOTAL_MESES = 12;
		double somaTemperaturas = 0.0;

		System.out.println("Digite a temperatura média de cada mês:");

		for (int i = 0; i < TOTAL_MESES; i++) {
			System.out.printf("Temperatura de %s: ", meses[i]);

			double temperaturaLida = leitor.nextDouble();

			temperaturas.add(temperaturaLida);
			somaTemperaturas += temperaturaLida;
		}

		leitor.close();

		double mediaAnual = somaTemperaturas / TOTAL_MESES;

		System.out.printf("A MÉDIA ANUAL das temperaturas é: %.2f\n", mediaAnual);

		System.out.println("\nMeses com TEMPERATURA ACIMA da média:");

		for (int i = 0; i < TOTAL_MESES; i++) {

			double tempAtual = temperaturas.get(i);

			if (tempAtual > mediaAnual) {

				String nomeDoMes = meses[i];

				System.out.printf("%d - %s: %.2f\n", (i + 1), nomeDoMes, tempAtual);
			}
		}
	}
}