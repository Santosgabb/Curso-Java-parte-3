
public class PrincipalCarro {

	public static void main(String[] args) {
		//Criaçao dos obj e utilizando todos os contrutor
		Carro carro1 = new Carro();//padrao 
		Carro carro2 = new Carro("Ferrari", "Veneno");// 2 parametros
		Carro carro3 = new Carro("Audi","Tt", 2025);// todos parametros
		
		//saida dp resultado
		carro1.exibirDetalhe();
		carro2.exibirDetalhe();
		carro3.exibirDetalhe();
	}

}
