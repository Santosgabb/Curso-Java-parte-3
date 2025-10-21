package atividade;

public class SalaDeAula {
	// Variável estática para contar o número total de alunos
	static int totalAlunos = 0;
	
	// Método estático para adicionar alunos
	public static void addAluno() {
		totalAlunos++;
	}
	// Método estático para exibir o número total de alunos
	public static void exibirTotal() {
		System.out.println("Total de Alunos: "+totalAlunos );
	}

}
