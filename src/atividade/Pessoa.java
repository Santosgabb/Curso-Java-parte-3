package atividade;

public class Pessoa {
	// atributos com diferente modificadores
	public String nome; // so é acessado pelo get e sett
	private int idade; // qlq classe acessa
	protected String endereco; // so no mesmo pacote ,subclasse
	int telefone; // default
	// seria a sobrecarga de construtores mas o exercicio nao pediu

	
	//criação dos getters e setters que irao acessar e modificar os atributos da classe
	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public int getTelefone() {
		return telefone;
	}

	public void setTelefone(int telefone) {
		this.telefone = telefone;
	}

}
