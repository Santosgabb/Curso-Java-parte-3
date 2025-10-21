package atividade;

public class Personagem {
	// atributos
	private String nome;
	private int nivelPder;

	// construtor e sobrecarga
	public Personagem() {
	}
	public Personagem(String nomeI) {
		nome = nomeI;
		nivelPder = 0;
	}
	public Personagem(String nomeI, int nivelP) {
		nome = nomeI;// o uso do this é obg quando o nome que ha no parametro tem o mesmo nome do
		nivelPder = nivelP;	// atibuto
	}
	//metodo que aumenta de 10 em 10 o poder 
	public void tentarAumentarNivelDePoder() {
		 nivelPder +=10;
	}
	 //metodo que modifica o objeto
	public void mudarPersonagem (Personagem per, String novoNome) {
		per.nome = novoNome;
	}
	//exibir Informacoes
	public void exibirInfo() {
		System.out.println("Bem vindo ao Mundo ;) ");
		System.out.println("Nome do Personagem: " + nome);
		System.out.println("Nivel de poder: " + nivelPder);
		System.out.println();
		
	}
	
}