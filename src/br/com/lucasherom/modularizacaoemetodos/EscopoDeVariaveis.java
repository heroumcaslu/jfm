package br.com.lucasherom.modularizacaoemetodos;

public class EscopoDeVariaveis {
	public static void main(String[] args) {

		int idade = 18;
		if (idade > 18) {
			String mensagem = "O usuário é maior de idade";
			if(idade < 21) {
				mensagem = "O usuário não pode beber nos EUA";
			}
			System.out.println(mensagem);
			
		}
		String mensagem = "";
		System.out.println(mensagem);

	}
}
