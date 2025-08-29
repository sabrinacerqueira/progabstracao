package br.edu.fatecpg.progabstracao.model;

public class Carro {
	public String marca;
	public String modelo;
	public int ano;
	public boolean ligado;
	
	public void ligar() {
		if(ligado == false) {
			ligado = true;
			System.out.println("Carro Ligado!");
		}
		else {
			System.out.println("O Carro já está ligado.");
		}
		
	}
	public void acelerar() {
		if(ligado == false) {
			System.out.println("Carro desligado.");
		}
		else {
			System.out.println("Carro Andando...");
		}
	}
	public void desligar() {
		if(ligado == true) {
			ligado = false;
			System.out.println("Carro Desligado!");
		}
		else {
			System.out.println("O carro já está desligado.");
		}
	}
}
