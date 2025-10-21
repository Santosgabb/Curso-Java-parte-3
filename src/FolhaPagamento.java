
import empresa.dados.Funcionario;// esta importando uma classe de outro packpage

public class FolhaPagamento {
	public static void main(String[] args) {
		// Criação de outro objeto do import que foi criado acima 
		Funcionario fun = new Funcionario("Gabriel",9000);
		
		//exibindo o metodo criado
	System.out.println(fun.obterInfo());
	
	
	}

}
