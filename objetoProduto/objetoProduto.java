package Encapsulamento.objetoProduto;

import Encapsulamento.produto.Produto;

public class objetoProduto {

	public static void main(String[] args) {

		Produto p1 = new Produto();

		p1.setNome("Caderno");
		p1.setPreco(15.90);

		p1.exibirInformacoes();

		System.out.println("\nTestando dados inválidos:");
		p1.setNome("");
		p1.setPreco(-10);

		p1.exibirInformacoes();
	}
}
