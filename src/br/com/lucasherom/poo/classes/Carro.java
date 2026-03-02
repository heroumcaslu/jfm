package br.com.lucasherom.poo.classes;

import java.util.Objects;

public class Carro {

	private String modelo;
	private String placa;
	private String marca;
	
	public Carro() {
		super();
	}
	
	public Carro(String modelo, String placa, String marca) {
		this.modelo = modelo;
		this.placa = placa;
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}
	
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getPlaca() {
		return placa;
	}
	public void setPlaca(String placa) {
		this.placa = placa;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	
	public String getSlogan() {
		
		if("VW".equals(this.marca)) {
			return "Das Auto";
		} else if("Logan".equals(this.marca)) {
			return "Logan slogan";
		}
		return "Não encontrado";
		
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(marca, modelo, placa);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Carro other = (Carro) obj;
		return Objects.equals(marca, other.marca) && Objects.equals(modelo, other.modelo)
				&& Objects.equals(placa, other.placa);
	}

	@Override
	public String toString() {
		return "Carro [modelo=" + modelo + ", placa=" + placa + ", marca=" + marca + "]";
	}
	
}
