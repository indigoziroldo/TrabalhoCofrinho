package trabalho.uninter.cofrinho;

public class CofrinhoApplication { // main da aplicação

	public static void main(String[] args) {
		// inicializamos a classe Cofrinho, com todos os métodos e a lista de moedas
		Cofrinho cofrinho = new Cofrinho();

		// adicionamos certos valores para a lista de moedas, passando o TIPO da moeda
		cofrinho.adicionarMoeda(new Euro(10.0));
		cofrinho.adicionarMoeda(new Dolar(10.0));
		cofrinho.adicionarMoeda(new Real(10.0));

		// removemos 0.5 Real
		cofrinho.removerMoeda(new Real(0.5));

		// listamos as moedas e seus valores de câmbio
		cofrinho.listagemMoedas();

		// total convertido de cada moeda e a soma total com o real
		cofrinho.totalConvertido();

	}

}
