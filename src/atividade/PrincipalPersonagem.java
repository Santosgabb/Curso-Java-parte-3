package atividade;

public class PrincipalPersonagem {

	public static void main(String[] args) {
		// Criação de obj pra cada cada construtor
		Personagem persona = new Personagem();
		Personagem persona1 = new Personagem("Gabigol brow");
		Personagem persona2 = new Personagem("Babigol",0);
		
		System.out.println("Poder e nome antes de utilizar os metodos");
		persona2.exibirInfo();//mostra cm está o obj
		//add os metodos 
		persona2.tentarAumentarNivelDePoder();// aumento de poder
		persona2.tentarAumentarNivelDePoder();
		persona.mudarPersonagem(persona2, "Goku");
		//saida 
		persona2.exibirInfo();
		
	}

}
