package Encapsulamento.objetoContaBancaria;

import Encapsulamento.contaBancaria.contaBancaria;
import java.util.Scanner;

public class objetoContaBancaria {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		contaBancaria conta = new contaBancaria(100000.00);
		System.out.println("Saldo inicial: R$ " + conta.getSaldo());

		System.out.print("Digite o valor para depositar: ");
		double valorDeposito1 = entrada.nextDouble();
		conta.depositar(valorDeposito1);

		System.out.print("Digite outro valor para depositar: ");
		double valorDeposito2 = entrada.nextDouble();
		conta.depositar(valorDeposito2);

		System.out.println("Saldo após depósitos: R$ " + conta.getSaldo());

		System.out.print("Digite o valor para sacar: ");
		double valorSaque = entrada.nextDouble();
		conta.sacar(valorSaque);

		System.out.println("Saldo final: R$ " + conta.getSaldo());

		entrada.close();
	}
}
