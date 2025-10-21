
public class PricipalProduto {

	public static void main(String[] args) {
		// Criação do obj
		Produto p = new Produto("Camisa do Flamengo ", 750.00, 10);
		
		System.out.println(p.exibirInfo());//exibindo o metodo String
		p.aumentaValor(200);//pega o valor e leva para o metodo p fazer a execução
		System.out.println();
		p.exibirInformacoes();//exibindo um metodo void
	}
}