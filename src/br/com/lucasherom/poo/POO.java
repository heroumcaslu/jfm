package br.com.lucasherom.poo;

import br.com.lucasherom.poo.classes.Animal;
import br.com.lucasherom.poo.classes.Cachorro;
import br.com.lucasherom.poo.classes.Carro;
import br.com.lucasherom.poo.classes.Gato;

public class POO {
	
	public static void main(String[] args) {
		
		Carro carro = new Carro();
		
		System.out.println(carro);
		carro.setMarca("VW");
		carro.setModelo("T-Cross");
		carro.setPlaca("BBB-0001");
		System.out.println(carro);
		
		System.out.println("Modelo: "+carro.getMarca());
		carro.setModelo("Polo");
		
		String slogan = carro.getSlogan();
		System.out.println(slogan);
		
		Carro carro2 = new Carro("T-Cross", "AAA-0000", "VW");
		Carro carro3 = new Carro("T-Cross", "AAA-0000", "VW");
		Carro carro4 = new Carro("T-Cross", "AAA-0020", "VW");
		Carro carro5 = new Carro("T-Cross", "AAA-0040", "VW");
		
		if(carro2.equals(carro3)) {
			
			System.out.println("São iguais");
			
		} else {
			System.out.println("Não são iguais");
		}

		Animal animal = new Cachorro();
		Animal animal2 = new Gato();
		
		animal.emitirSom();
		if(animal instanceof Cachorro) {
			Cachorro cachorro = (Cachorro) animal;
			cachorro.baguncar();
			cachorro.brincar();
		}
		
		
	}

}
