package br.com.lucasherom.excecoes;

import java.io.FileReader;
import java.io.IOException;

public class Main {
	public static void main(String[] args) {
		
//		try {
//			double resultado = 16/0;
//			System.out.println(resultado);
//		} catch(ArithmeticException e) {
//			System.out.println(e.getMessage());
//			e.printStackTrace();
//		} finally {
//			System.out.println("Bloco finally executado");
//		}
//		
//		try(FileReader file = new FileReader("dados.txt")) {
//		
//		
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		Conta conta = new Conta(100);
		
		try {
			conta.sacar(800);
		} catch (OperacaoInvalidaException e) {
			e.printStackTrace();
		}
		
		System.out.println(conta.getSaldo());
		
		
	}
}
