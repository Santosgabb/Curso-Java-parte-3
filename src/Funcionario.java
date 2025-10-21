
public class Funcionario {
	// atributo c os controladores de aesso
	private String nome;
	public double salario;

	// criação do construtos
	public Funcionario(String nomeInit, double salarioInit) {
		nome = nomeInit;
		salario = salarioInit;
	}

	/*
	 * Os contrutores servem para inicializar o objeto os metodos servem para exibir
	 * informações e ter outras acoes como somar
	 */
	public String obterInfo() {
		return "Nome: " + nome + "| Salario: " + salario;
	}
	
	//SobreCarga de metodos Possui o mesmo nome mas tem parametros diferente e o tipo é diferente um e int o outro e double
	public void aumentaSalario(double aumentoI) {
		salario += aumentoI;
		// aumentoI +=1000;Se essa linha de codigo fosse antes da de cima o o parametro
		// ia receber o valor que esta sendo passado
	}
	public void aumentaSalario(int porcent) {
		salario += salario * porcent /1000 ;
	}
	
	// metodo para alterar o salario
	public void alteraSalario(Funcionario fun, double novoSalario) {
		fun.salario = novoSalario;// aqui está pegando o salario do atributo e esta igualando com o novo salario
	}
}