package atividade;

public class PrincipalLivro {

	public static void main(String[] args) {
		// // Testando o construtor padrão
		Livro livro = new Livro();
		System.out.println("Titulo :" + livro.titulo);
		// Não é possível acessar diretamente 'autor' pois é private
		// System.out.println("Autor: " + livro.autor);
		System.out.println("Ano de Publicação: " + livro.anoPublicado);
		System.out.println("Preço: " + livro.preco);

		// Testando o contrutor cm 2 parametro
		Livro livro1 = new Livro("A volta", "gr");
		System.out.println("Titulo :" + livro1.titulo);
		// Não é possível acessar diretamente 'autor' pois é private
		// System.out.println("Autor: " + livro1.autor);

		Livro livro2 = new Livro("A Muralha", "Bronw star", 2000, 155.0);
		System.out.println("Título: " + livro2.titulo);
		// Não é possível acessar diretamente 'autor' pois é private
		// System.out.println("Autor: " + livro3.autor);
		System.out.println("Ano de Publicação: " + livro2.anoPublicado);
		System.out.println("Preço: " + livro2.preco);
		System.out.println("-----------");
		// exibindo a Informacoew
		livro.exibirInfo();
		livro1.exibirInfo();
		livro2.exibirInfo();

	}

}
