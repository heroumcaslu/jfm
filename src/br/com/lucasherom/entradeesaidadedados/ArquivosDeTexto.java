package br.com.lucasherom.entradeesaidadedados;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ArquivosDeTexto {

	public static void main(String[] args) {
		
		File file = new File("dados.csv");
		
		try(BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
			
			bw.write("Nome;Idade");
			bw.newLine();
			bw.write("Lucas;25");
			bw.newLine();
			bw.write("Pedro;22");
			bw.newLine();
			bw.write("Alex;24");
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		try(BufferedReader br = new BufferedReader(new FileReader(file))) {
			
			String line;
			while((line = br.readLine()) != null) {
				if(line.startsWith("Nome")) {
					continue;
				}
				String[] dados = line.split(";");
				System.out.println(String.format("%s tem %s anos", dados[0], dados[1]));
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
	}
	
}
