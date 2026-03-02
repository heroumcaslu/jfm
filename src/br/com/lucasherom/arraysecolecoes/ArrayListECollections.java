package br.com.lucasherom.arraysecolecoes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class ArrayListECollections {

	public static void main(String[] args) {
		
		ArrayList<String> nomes = new ArrayList<>();
		
		nomes.add("Pedro");
		nomes.add("Thiago");
		nomes.add("João");
		
		String string = nomes.get(0);
		System.out.println(string);
		int size = nomes.size();
		System.out.println(size);
		boolean contains = nomes.contains("Pedro");
		System.out.println(contains);
		nomes.set(0, "Lucas");
		System.out.println(nomes.toString());
		boolean contains2 = nomes.contains("Pedro");
		System.out.println(contains2);
		nomes.remove(0);
		System.out.println(nomes.toString());
		
		Collections.sort(nomes);
		System.out.println("Sort: "+ nomes.toString());
		Collections.reverse(nomes);
		System.out.println("Reversed: "+nomes.toString());
		
		nomes.addAll(Arrays.asList("Matheus", "Vitor", "Arnaldo", "Ricardo"));
		System.out.println("Antes do shuffle: "+nomes.toString());
		Collections.shuffle(nomes);
		System.out.println("Depois do shuffle: "+nomes.toString());
		
		
		
//		nomes.clear();
		System.out.println(nomes.toString());
		
		
	}
	
}
