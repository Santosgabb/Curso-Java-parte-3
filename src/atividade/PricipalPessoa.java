package atividade;

public class PricipalPessoa {

	public static void main(String[] args) {
		//criação de objeto
		Pessoa p = new Pessoa();
		//acessando o atributo da classe
		p.nome= "Gabriel";
		//quando o atributo é private para acessalo de outra classe atraves do get e set
		p.getIdade();// acessa a idade
		System.out.println("Idade antes do Set: "+ p.getIdade());
		p.setIdade(22); // modifica o valor que estava e coloca outro
		p.endereco = "Rua das Flores, casa 33";
		p.telefone = 91552278;
		
		//saida d q foi preenchido
		System.out.println("Nome: "+ p.nome);
		System.out.println("Idade: "+ p.getIdade());
		System.out.println("Endereço: "+ p.endereco);
		System.out.println("Telefone: "+ p.telefone);
		
		
	}

}
