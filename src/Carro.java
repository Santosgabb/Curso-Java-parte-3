
public class Carro {
	// atributos
	String marca;
	String modelo;
	int ano;

	// Sobrecarga de contrutores Padrão
	public Carro() {
		marca = "Desconhecido";
		modelo = "Desconhecido";
		ano = 0;
	}

	// com meio parametro 2 parametro
	public Carro(String marcaInit, String modeloInit) {
		marca = marcaInit;
		modelo = modeloInit;
		ano = 0;//valor padrao p ano
	}
	// com todos atributos
	public Carro(String marcaInit, String modeloInit, int anoInit) {
		marca = marcaInit;
		modelo = modeloInit;
		ano = anoInit;
	}

	// metodo p exibir detalhe
	public void exibirDetalhe() {
		System.out.println("Marca: " + marca);
        System.out.println("Modelo: " +modelo );
        System.out.println("Ano: " + ano);
        System.out.println("------------");
	}
}
