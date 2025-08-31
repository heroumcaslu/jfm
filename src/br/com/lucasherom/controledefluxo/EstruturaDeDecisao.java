package br.com.lucasherom.controledefluxo;

public class EstruturaDeDecisao {
	public static void main(String[] args) {
		
		int idade = 21;
		
		if(idade < 18) {
			System.out.println("O usuário é menor de idade");
		} else if (idade >= 18 && idade <= 21) {
			System.out.println("O usuário não pode beber bebidas alcoolicas");
		} else if(idade >= 21) {
			System.out.println("O usuário é maior de idade");
		} else {
			System.out.println("Nenhuma condição foi satisfeita");
		}
		
		
		int dia = 10;
		
		switch(dia) {
			

		case 1:
			System.out.println("Domingo");
			break;
		case 2:
			System.out.println("Segunda");
			break;
		case 3:
			System.out.println("Terça");
			break;
		case 4:
			System.out.println("Quarta");
			break;
		case 5:
			System.out.println("Quinta");
			break;
		case 6:
			System.out.println("Sexta");
			break;
		case 7:
			System.out.println("Sábado");
			break;
		default:
			System.out.println("Opção inválida");
			break;

		
		}
		
		
		
	}
}
