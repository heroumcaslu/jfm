package br.com.lucasherom.variaveiseconstantes;

public class Operadores {
	public static void main(String[] args) {
		
		int valor1 = 11;
		int valor2 = 11;
		// Operadores aritmeticos + - * / %
		
		System.out.println(valor1 + valor2);
		System.out.println(valor1 - valor2);
		System.out.println(valor1 * valor2);
		System.out.println(valor1 / valor2);
		System.out.println(valor1 % valor2);
		
		System.out.println("======================================================================");
		// Operadores relacionais == != > < >= <=
		
		System.out.println(valor1 == valor2);
		System.out.println(valor1 != valor2);
		System.out.println(valor1 > valor2);
		System.out.println(valor1 < valor2);
		System.out.println(valor1 >= valor2);
		System.out.println(valor1 <= valor2);
		
		System.out.println("======================================================================");
		// Operadores lógicos && || !
		
		boolean condicao1 = valor1 > 10;
		boolean condicao2 = valor2 > 10;
		
		System.out.println(condicao1 && condicao2);
		System.out.println(condicao1 || condicao2);
		System.out.println(!condicao1 ||!condicao2);
		
	}
}
