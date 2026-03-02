package br.com.lucasherom.poo.classes;

public abstract class Animal {
	
	private String nomeCientifico;
	protected int idade;
	
	public abstract void emitirSom();
	
	public String getNomeCientifico() {
		return nomeCientifico;
	}
	
	public void setNomeCientifico(String nomeCientifico) {
		this.nomeCientifico = nomeCientifico;
	}
	
	public int getIdade() {
		return idade;
	}
	
	public void setIdade(int idade) {
		this.idade = idade;
	}
	
}
