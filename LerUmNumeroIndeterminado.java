package Exe3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class LerUmNumeroIndeterminado {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);
		List<Double> notas = new ArrayList<>();
		double notaAtual;

		System.out.println("Digite as notas. Digite -1 para PARAR.");

		do {
			System.out.print("Nota (ou -1 para sair): ");

			notaAtual = entrada.nextDouble();

			if (notaAtual != -1) {
				notas.add(notaAtual);
			}
		} while (notaAtual != -1);

		entrada.close();

		if (notas.isEmpty()) {
			System.out.println("\nNenhuma nota informada. Fim do programa.");
			return;
		}

		int quantidade = notas.size();
		System.out.println("a) Quantidade de notas lidas: " + quantidade);

		System.out.print("b) Notas na ordem de entrada: ");
		for (double n : notas) {
			System.out.print(n + " ");
		}
		System.out.println();

		List<Double> notasInversas = new ArrayList<>(notas);
		Collections.reverse(notasInversas);

		System.out.println("c) Notas na ordem inversa (abaixo um do outro):");
		for (double n : notasInversas) {
			System.out.println(n);
		}

		double soma = 0;
		for (double n : notas) {
			soma += n;
		}
		System.out.printf("d) Soma total das notas: %.2f\n", soma);

		double media = soma / quantidade;
		System.out.printf("e) Média das notas: %.2f\n", media);

		int acimaDaMedia = 0;
		for (double n : notas) {
			if (n > media) {
				acimaDaMedia++;
			}
		}
		System.out.println("f) Quantidade de notas acima da média: " + acimaDaMedia);

		int abaixoDeSete = 0;
		for (double n : notas) {
			if (n < 7.0) {
				abaixoDeSete++;
			}
		}
		System.out.println("g) Quantidade de notas abaixo de 7.0: " + abaixoDeSete);

		System.out.println("\n--- FIM DO PROGRAMA DE ANÁLISE ---");
	}
}