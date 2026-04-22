package br.com.fiapdelivery.model;

public class Rota {
	private Pacote encomenda;
	private Veiculo transporte;
	
	public Rota(Pacote encomenda, Veiculo transporte) {
		this.encomenda = encomenda;
		this.transporte = transporte;
	}
	
	public void trajeto() {
		System.out.println("Levando o pacote: " + encomenda.getCodigo() + " no veículo de placa:  " + transporte.getPlaca());
	}

}
