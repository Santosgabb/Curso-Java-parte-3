package empresa.dados;

public class Funcionario {
	//atributo c os controladores de aesso
	private String nome;
	private double salario;

	//criação do construtos
	public Funcionario(String nomeInit, double salarioInit) {
		nome = nomeInit;
		salario = salarioInit;
	}
	/*Os contrutores servem para inicializar o objeto
	 * os metodos servem para exibir informações e ter outras acoes como somar 
	 */
	public String obterInfo() {
		return "Nome: "+ nome + "Salario: " + salario;
	}
}
