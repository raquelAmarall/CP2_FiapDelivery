package br.com.fiapdelivery.model;

public class Veiculo {
		private String placa;
		private double capacidade;
		
		
		public Veiculo(String placa, double capacidade){
			this.setCapacidade(capacidade);
			this.setPlaca(placa);		
		}
		
		public String getPlaca() {
			return this.placa;
		}
		
		public void setPlaca(String placa) {
			this.placa = placa;
		}
		
		public double getCapacidade() {
			return this.capacidade;
		}
		
		public void setCapacidade(double capacidade) {
			if (capacidade <= 0) {
				System.out.println("Capacidade não pode ser menor ou igual a 0");			
			} else {
				this.capacidade = capacidade;
			}
		}


	}

