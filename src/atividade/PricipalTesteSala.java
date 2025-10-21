package atividade;

public class PricipalTesteSala {

	public static void main(String[] args) {
		// Criando instâncias da classe SalaDeAula
		SalaDeAula sala1 =new SalaDeAula();
		SalaDeAula sala2 =new SalaDeAula();
		SalaDeAula sala3 =new SalaDeAula();
		
		
	
		
		// Adicionando alunos
		SalaDeAula.addAluno();
		SalaDeAula.addAluno();
		SalaDeAula.addAluno();
		
		// Exibindo o número total de alunos
		SalaDeAula.exibirTotal();
		
	}

}
