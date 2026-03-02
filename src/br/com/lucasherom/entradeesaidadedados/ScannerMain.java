package br.com.lucasherom.entradeesaidadedados;

import java.util.Scanner;

public class ScannerMain {
	public static void main(String[] args) {
		
		try(Scanner scanner = new Scanner(System.in)) {

			System.out.println("Digite seu nome:");
			String nome = scanner.nextLine();
			
			System.out.println("Digite sua idade:");
			int idade = scanner.nextInt();
			scanner.nextLine();
			
			System.out.println("Digite um comentário:");
			String comentario = scanner.nextLine();
			
			System.out.println("Nome: " + nome);
			System.out.println("Idade: " + idade);
			System.out.println("Comentário: " + comentario);
			
		}
		
		
	}
}
