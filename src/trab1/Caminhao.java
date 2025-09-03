package trab1;

public class Caminhao extends Veiculo{

	private double CapacidadeCarga;

	public double getCapacidadeCarga() {
		return CapacidadeCarga;
	}

	public void setCapacidadeCarga(double capacidadeCarga) {
		CapacidadeCarga = capacidadeCarga;
	}

	@Override
	public double calcularAluguel(int dias) {
		return (getValorDiaria() * dias) + 200.0 ;//taxa de manutenção
	}
	
	
}
