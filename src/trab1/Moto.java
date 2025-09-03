package trab1;

public class Moto extends Veiculo{

	private int Cilindrada;

	public int getCilindrada() {
		return Cilindrada;
	}

	public void setCilindrada(int cilindrada) {
		Cilindrada = cilindrada;
	}

	@Override
	public double calcularAluguel(int dias) {
		double total = (getValorDiaria() * dias);
		return total * 0.95;//desconto no valor total
		
	}
	
	
}
