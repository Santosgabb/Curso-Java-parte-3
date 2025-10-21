
public class Produto {
	// atributos privados
	private String nome;
	private double preco;
	private int qtdEst;

	// empty constructor Sobrecarga de construtores
	public Produto() {
	}

	// Create contructor c argument
	public Produto(String nomeInit, double precoInit, int qtdInit) {
		nome = nomeInit;
		preco = precoInit;
		qtdEst = qtdInit;
	}
	//com 2 argumentos
	public Produto(String nomeInit, int qtdInit) {
		nome = nomeInit;
		preco = 0;
		qtdEst = qtdInit;
	}

	// exibe uma mensagem pq o tipo é String
	public String exibirInfo() {
		return "Produto: " + nome + "|Preço com Desconto: " + preco + "|Quantidade em estoque: " + qtdEst;
	}
	
	public void exibirInformacoes() {
		System.out.println("Nome: " + nome);
		System.out.println("Preço: " + preco);
		System.out.println("Quantidade em Estoque: " + qtdEst);
		System.out.println();
		}


	// criaçao do metodo com parametro
	public void aumentaValor(double precoI) {
		// A variavel q usa aqui e a do parametro mas tmb é possivel usar o atributo da
		// classe
		precoI *= 0.10;
		System.out.println("Usando o metodo com parametro :" + precoI);
		// usando o atributo da classe
		System.out.println("Atributo da classe "+ preco);// esta referindo ao atributo da classe
	}
}