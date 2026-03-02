package br.com.lucasherom.poo.classes;

import br.com.lucasherom.poo.interfaces.Brincalhao;

public class Gato extends Animal implements Brincalhao {

	@Override
	public void emitirSom() {
		
		System.out.println("Miau");
		
	}

	@Override
	public void brincar() {
		System.out.println("Pegar bola de pelo");
	}

}
