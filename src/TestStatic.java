
public class TestStatic {
	/*
	 * Metodos static e sobrecarga
	 * 
	 */
	public static void exibirValor(String str) {
		System.out.println("A String é : " + str);
	}

	public static void exibirValor(int a) {
		System.out.println("O valor inteiro é : " + a);
	}
	
	
	
// metodo main é static pertence a classe TestStatic e nao ao objeto
	public static void main(String[] args) {

		
		//aqui esta tudo na mesmaclasse o motivo d chamar o metodo static sem chamar a classe
		// atravez do static permite utilizar um metodo desse modelo direto atraves do
		exibirValor(33);// // Como estamos na MESMA classe, podemos chamar direto
		exibirValor("Oi");
	}

}
