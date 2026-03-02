package br.com.lucasherom.arraysecolecoes;

public class IteracaoComArrays {

	public static void main(String[] args) {
		int[] numeros = {1,3,5,7};
		
//		for(int i = 0; i < numeros.length; i++) {
//			
//			System.out.println("Posicao: " + i);
//			System.out.println("Elemento: " + numeros[i]);
//			
//		}
		
//		for(int numero: numeros) {
//			
//			System.out.println("Elemento: " + numero);
//			
//		}
		
//		int index = 0;
//		while(index < numeros.length) {
//			
//			System.out.println("Posicao: " + index);
//			System.out.println("Elemento: " + numeros[index]);
//			index++;
//			
//		}
		
		String[][] cursos = {{"Matematica", "Economia", "Engenharia"},
				{"Pscicologia", "Odontologia", "Medicina"},
			{"Historia", "Sociologia", "Filosofia"}};
		
//		for(int i = 0; i < cursos.length; i++) {
//			
//			for(int j = 0; j < cursos[i].length; j++) {
//				
//				System.out.print(cursos[i][j]+", ");
//				
//			}
//			System.out.println("");
//			
//		}
		
//		for(String[] turnos: cursos) {
//			
//			for(String disciplina: turnos) {
//				
//				System.out.print(disciplina+", ");
//				
//			}
//			System.out.println("");
//			
//		}
		
		int index = 0;
		while (index < cursos.length) {

			int index2 = 0;
			while (index2 < cursos[index].length) {

				System.out.print(cursos[index][index2] + ", ");
				index2++;

			}
			System.out.println("");
			index++;
		}
		
		
	}
	
}
