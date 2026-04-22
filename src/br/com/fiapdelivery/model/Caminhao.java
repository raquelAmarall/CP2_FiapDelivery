package br.com.fiapdelivery.model;

public class Caminhao extends Veiculo{
	private int eixo;
	
	public Caminhao(String placa, double capacidade, int eixo){
		super(placa, capacidade);
		this.setEixo(eixo);		
	}

	public int getEixo() {
		return this.eixo;
	}
	
	public void setEixo(int eixo) {
		if (eixo <= 0) {
			System.out.println("Eixo Inválido");
		}else {
			this.eixo = eixo;			
		}
	}


}
