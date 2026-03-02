package br.com.lucasherom.poo.classes;

import br.com.lucasherom.poo.interfaces.Bagunceiro;
import br.com.lucasherom.poo.interfaces.Brincalhao;

public class Cachorro extends Animal implements Brincalhao, Bagunceiro {

	@Override
	public void emitirSom() {
		System.out.println("Au au!");
	}
	
	public void setIdade(int idade) {
		idade = idade * 10;
		super.idade = idade;
	}
	
	public void emitirSom(String brinquedo) {
		System.out.println("Barulho do brinquedo");
	}

	@Override
	public void baguncar() {
		
		System.out.println("Bagunçar");
		
	}

	@Override
	public void brincar() {
		System.out.println("Brincar");
	}

}
