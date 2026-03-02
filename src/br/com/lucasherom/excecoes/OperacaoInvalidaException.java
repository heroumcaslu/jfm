package br.com.lucasherom.excecoes;

public class OperacaoInvalidaException extends Exception {

	public OperacaoInvalidaException() {
		super("Operação não pôde ser concluida.");
	}
	
}
