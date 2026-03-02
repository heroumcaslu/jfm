package br.com.lucasherom.excecoes;

public class Conta {
	
	private double saldo;
	
	public Conta() {
		
	}
	
	public Conta(double saldo) {
		this.saldo = saldo;
	}
	
	
	public double getSaldo() {
		return saldo;
	}
	
	public void sacar(double valor) throws OperacaoInvalidaException {
		
		if(this.saldo - valor < 0.0) {
			throw new OperacaoInvalidaException();
		}
		
		this.saldo = saldo - valor;
		
	}

}
