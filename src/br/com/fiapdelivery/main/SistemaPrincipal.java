package br.com.fiapdelivery.main;

import br.com.fiapdelivery.model.Caminhao;
import br.com.fiapdelivery.model.Moto;
import br.com.fiapdelivery.model.Pacote;
import br.com.fiapdelivery.model.Rota;

public class SistemaPrincipal {

	public static void main(String[] args) {
		System.out.println(" --- Sistema Fiap Delivery ---");
		
		Caminhao carreta = new Caminhao("AAA-123", 500, 8);
		Moto vespa = new Moto("ABC-123", 3, true);
		
		Pacote encomenda1 = new Pacote("A12345", 3, "Pendente");
		Pacote encomenda2 = new Pacote("14A34DCB", 10, "Pendente");
		
		Rota entrega1 = new Rota(encomenda1, vespa);
		entrega1.trajeto();
		Rota entrega2 = new Rota(encomenda2, carreta);
		entrega2.trajeto();
		

	}

}
