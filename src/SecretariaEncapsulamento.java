
public class SecretariaEncapsulamento {

	public static void main(String[] args) {
		// criação de objeto
		AlunoEncapsulamento aluno = new AlunoEncapsulamento();
		aluno.setNome("Gabriel ryan");// atravez do set está alterando o nome
		aluno.setMateria("POO");
		System.out.println("Nome do Aluno: "+ aluno.getNome() + " Materia: "+ aluno.getMateria());
		
		
		aluno.setNome("Gabriel ");
		aluno.setMateria("PO");
		System.out.println("Nome do Aluno: "+ aluno.getNome() + " Materia: "+ aluno.getMateria());

	}

}
