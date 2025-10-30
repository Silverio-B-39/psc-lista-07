package Exe2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PerguntasSobreOCrime {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		List<String> perguntas = new ArrayList<>();
		perguntas.add("Telefonou para a vítima?");
		perguntas.add("Esteve no local do crime?");
		perguntas.add("Mora perto da vítima?");
		perguntas.add("Devia para a vítima?");
		perguntas.add("Já trabalhou com a vítima?");

		int contadorSim = 0;

		System.out.println("Responda 'Sim' ou 'Não' para cada pergunta.");

		for (String pergunta : perguntas) {
			System.out.print(pergunta + " (Sim/Não): ");

			String resposta = scanner.nextLine().trim().toLowerCase();

			if (resposta.equals("sim")) {
				contadorSim++;
			}
		}

		scanner.close();

		String classificacaoFinal;

		if (contadorSim == 5) {
			classificacaoFinal = "Assassino";
		} else if (contadorSim >= 3 && contadorSim <= 4) {
			classificacaoFinal = "Cúmplice";
		} else if (contadorSim == 2) {
			classificacaoFinal = "Suspeita";
		} else {
			classificacaoFinal = "Inocente";
		}

		System.out.println("Total de respostas 'Sim': " + contadorSim);
		System.out.println("Classificação: **" + classificacaoFinal + "**");

	}
}