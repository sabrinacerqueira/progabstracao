package br.edu.fatecpg.progabstracao.view;
import br.edu.fatecpg.progabstracao.model.Carro;
public class Main {

	public static void main(String[] args) {
	
		Carro meuCarro = new Carro();	
		
		meuCarro.marca = "Renault";
		meuCarro.modelo = "Logan";
		meuCarro.ano = 2015;
		System.out.println("O ano do meuCarro é: " + meuCarro.ano);
		
		Carro meuCarroNovo = new Carro();
		meuCarroNovo.ano = 2025;
		System.out.println("O ano do meuCarroNovo é: "+ meuCarroNovo.ano);
		
		meuCarro.desligar();
		meuCarro.acelerar();
		meuCarro.ligar();
		meuCarro.acelerar();
		meuCarro.ligar();
		meuCarro.desligar();
		meuCarro.acelerar();
		
	}

}
