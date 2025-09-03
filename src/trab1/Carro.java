package trab1;

public class Carro extends Veiculo{

	private int QuantidadePortas;


	public int getQuantidadePortas() {
		return QuantidadePortas;
	}

	public void setQuantidadePortas(int quantidadePortas) {
		QuantidadePortas = quantidadePortas;
	}

	@Override
	public double calcularAluguel(int dias) {
		return (getValorDiaria() * dias) + 50.0;//taxa de limpeza
	}


	}
	
	
