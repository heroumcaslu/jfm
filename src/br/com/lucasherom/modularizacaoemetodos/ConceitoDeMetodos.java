package br.com.lucasherom.modularizacaoemetodos;

public class ConceitoDeMetodos {

	public static void main(String[] args) {
//		saudacao();
//		int somar = somar(11, 6);
//		int somar2 = somar(4, 6);
//		int somar3 = somar(20, 6);
//		int somar4 = somar(17, 6);
//		int somar5 = somar(9, 6);
		
		int valor1 = 10;
		int valor2 = 20;
		mudarValores(10, valor2);

		System.out.println(valor1);
		System.out.println(valor2);
		
//		System.out.println(somar);
//		System.out.println(somar2);
//		System.out.println(somar3);
//		System.out.println(somar4);
//		System.out.println(somar5);
//		
//		saudacao();
//		
//		saudacao("Lucas");
//		saudacao("Pedro");
//		saudacao("Thiago");
	}

	private static void mudarValores(int valor1, int valor2) {
		valor1 = 25;
		valor2 = 32;
	}

	private static void saudacao() {
		
		System.out.println("Olá, seja bem vindo!");
		
	}
	
	private static void saudacao(String nome) {
		
		System.out.println("Olá " + nome + ", seja bem vindo!");
		
	}	
	
	private static void saudacaoComParametro(String nome) {
		
		System.out.println("Olá " + nome + ", seja bem vindo!");
		
	}
	
	
	private static int somar(int valor1, int valor2) {
		return valor1 + valor2;
	}

}
