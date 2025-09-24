package Encapsulamento.produto;

public class Produto {

	private String nome;
	private double preco;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome != null && !nome.isEmpty()) {
			this.nome = nome;
		} else {
			System.out.println("Nome inválido. O nome não pode estar vazio.");
		}
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		if (preco >= 0) {
			this.preco = preco;
		} else {
			System.out.println("Preço inválido. O preço não pode ser negativo.");
		}
	}

	public void exibirInformacoes() {
		System.out.println("Produto: " + nome);
		System.out.println("Preço: R$ " + preco);
	}

}
