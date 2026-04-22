package br.com.fiapdelivery.model;

public class Pacote {
	private String codigo;
	private double peso;
	private String situacao;
	
	public Pacote(String codigo, double peso, String situacao){
		this.setCodigo(codigo);
		this.setPeso(peso);
		this.setSituacao(situacao);				
	}
	
	public String getCodigo() {
		return this.codigo;
	}
	
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	
	public double getPeso() {
		return this.peso;
	}
	
	public void setPeso(double peso) {
		if (peso <= 0) {
			System.out.println("O peso não pode ser menor ou igual a 0");			
		} else {
			this.peso = peso;
		}
	}

	public String getSituacao() {
		return this.situacao;
	}
	
	public void setSituacao(String situacao) {
		this.situacao = situacao;
	}

}
