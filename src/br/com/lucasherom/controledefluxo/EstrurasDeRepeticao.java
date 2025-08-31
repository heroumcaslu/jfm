package br.com.lucasherom.controledefluxo;

public class EstrurasDeRepeticao {
	public static void main(String[] args) {
		
		
//		for(int i = 1; i <= 100; i++) {
//			if(i % 2 != 0) {
//				continue;
//			}
//			System.out.println("Eu não vou andar de skate pelos corredores " + i);
//			if(i == 50) {
//				break;
//			}
//			
//		}
		
		
		int j = 1;
		while (j <= 100) {
			if (j % 2 != 0) {
				j++;
				continue;
			}
			System.out.println("Eu não vou andar de skate pelos corredores " + j);
			if(j == 50) {
				break;
			}
			j++;
		}
		
//		do {
//			System.out.println("Eu não vou andar de skate pelos corredores " + j);
//			j++;
//		} while(j <= 100);
		
	}
}
