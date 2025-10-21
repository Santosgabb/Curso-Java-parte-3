
public class Bolo {
	// Atributos de uma classe ou Variavel de instancia
	int qtdAcucar;// se nao definir o valor na classe main e nao atribuir um valor aq ele vai ser sempre 0

	public static void main(String[] args) {

		// criação de objeto q refere a class bolo
		/*
		 * Bolo é o tipo da variavel baseado na classe Bolo boloCho aponta para o obj
		 * criado new Bolo(); cria um novo objeto
		 */
		Bolo boloCho = new Bolo();
		boloCho.qtdAcucar = 200; // esta preenchendo o atributo da classe Bolo

		/* criação de outro objeto A classe Bolo serviu de referencia para a criaçao de
		 * outros bolo
		 */
		Bolo boloBau = new Bolo();
		boloBau.qtdAcucar = 10;

		System.out.println("1° Bolo e qtd de açucar: "+ boloCho.qtdAcucar);
		System.out.println("2° Bolo e qtd de açucar: "+ boloBau.qtdAcucar);

	}

}
