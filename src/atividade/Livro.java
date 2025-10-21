package atividade;

public class Livro {
	//atributos
	public String titulo;
	private String autor;
	protected int anoPublicado;
	double preco ; //modificador default
	
	//Sobrecarga de construtores PADRÂO
	public Livro() {
		titulo = "Desconhecido";
		autor = "Desconhecido";
		anoPublicado = 0;
		preco = 0.0;
	}
	//2Argumentos
	public Livro(String tituloI,String autorI ) {
	titulo = tituloI;
	autor = autorI;
	anoPublicado = 0;
	preco = 0.0;
	}
	//todos Argumentos
	public Livro(String tituloI,String autorI, int anoPublicadoI, double precoI ) {
		titulo = tituloI;
		autor = autorI;
		anoPublicado =anoPublicadoI ;
		preco = precoI;
	}
	//metodo de exibir Info
	public void exibirInfo() {
		System.out.println("Nome do livro: " + titulo);
		System.out.println("Nome do autor: " + autor);
		System.out.println("Ano publicado: "+ anoPublicado);
		System.out.println("Preço dp livro: " + preco);
		System.out.println();
	}	
}