
public class PrincipalFuncionario {

	public static void main(String[] args) {
		// obj
		Funcionario fun = new Funcionario("Gabriel", 5000);

		// exibindo o metodo criado e exibindo o salario inicial
		System.out.println(fun.obterInfo());

		fun.aumentaSalario(900);
		System.out.println(fun.obterInfo()); // primeiro aumento

		// Chamar o Metodo p alterar o salario
		fun.alteraSalario(fun, 9000.00);// escolhe qual funcionario vai alterar o salario
		System.out.println(fun.obterInfo());

		/*
		 * Passagem por referncia mexendo no salario fora do metodo
		 */
		fun.salario = 2000; // vai alterar por referencia
		System.out.println(fun.obterInfo());
		/*
		 * Entendendo o codigo acima O fun é a variavel q aponta para o obj salario é o
		 * atributo do obj e o valor e novo
		 */

		// entrou no outro metodo do mesmo nome mas c funções diferentes
		fun.aumentaSalario(300.00);
		System.out.println(fun.obterInfo());

		// utilizando a sobrecarga de metodos
		fun.aumentaSalario(170);// esta entrando no metodo q tem é do tipo Int
		System.out.println(fun.obterInfo());

	}

}
