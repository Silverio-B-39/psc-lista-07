package Exe4;

import java.util.Scanner;

public class ComissoesSimples {

	private static final double SALARIO_BASE = 200.00;
	private static final double COMISSAO_PERCENTUAL = 0.09; // 9%

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		int[] contadoresFaixas = new int[9];

		System.out.println("Informe as vendas brutas de cada vendedor.");
		System.out.println("Digite 0 para encerrar.");

		while (true) {
			System.out.print("\nVendas Brutas da semana: R$ ");
			double vendasBrutas = entrada.nextDouble();

			if (vendasBrutas <= 0) {
				break;
			}

			double comissao = vendasBrutas * COMISSAO_PERCENTUAL;
			double salarioTotal = SALARIO_BASE + comissao;

			System.out.printf("  > Salário Total Calculado: R$ %.2f\n", salarioTotal);

			if (salarioTotal >= 200 && salarioTotal <= 299) {
				contadoresFaixas[0]++;
			} else if (salarioTotal >= 300 && salarioTotal <= 399) {
				contadoresFaixas[1]++;
			} else if (salarioTotal >= 400 && salarioTotal <= 499) {
				contadoresFaixas[2]++;
			} else if (salarioTotal >= 500 && salarioTotal <= 599) {
				contadoresFaixas[3]++;
			} else if (salarioTotal >= 600 && salarioTotal <= 699) {
				contadoresFaixas[4]++;
			} else if (salarioTotal >= 700 && salarioTotal <= 799) {
				contadoresFaixas[5]++;
			} else if (salarioTotal >= 800 && salarioTotal <= 899) {
				contadoresFaixas[6]++;
			} else if (salarioTotal >= 900 && salarioTotal <= 999) {
				contadoresFaixas[7]++;
			} else if (salarioTotal >= 1000) {
				contadoresFaixas[8]++;
			}
		}

		entrada.close();

		for (int i = 0; i <= 7; i++) {
			int faixaInicial = (i + 2) * 100;
			int faixaFinal = faixaInicial + 99;

			System.out.printf("R$%d - R$%d: %d vendedor(es)\n", faixaInicial, faixaFinal, contadoresFaixas[i]);
		}

		System.out.printf("R$1000 em diante: %d vendedor(es)\n", contadoresFaixas[8]);

		System.out.println("\nPrograma encerrado.");
	}
}