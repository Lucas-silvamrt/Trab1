package trab1;

import java.util.ArrayList;

public class Locadora {

	public static void main (String[] args) {
		ArrayList<Veiculo> veiculos= new ArrayList<>();
		
		Carro c1 = new Carro();
		c1.setMarca("Fiat");
		c1.setModelo("");
		c1.setAno(2022);
		c1.setPlaca("abc-1234");
		c1.setValorDiaria(200);
		
        Moto m1 = new Moto();
		m1.setMarca("honda");
		m1.setModelo("cg 160");
		m1.setAno(2021);
		m1.setValorDiaria(100);
		m1.setPlaca("xyz-9876");
		
        Caminhao c2 = new Caminhao();
        c2.setMarca("volvo");
        c2.setModelo("FH");
        c2.setAno(2019);
        c2.setValorDiaria(300);
        c2.setPlaca("hkg-4231");
        
        int diasAluguel = 5;
        veiculos.add(c1);
        veiculos.add(m1);
        veiculos.add(c2);
        
        
        for (Veiculo veiculo : veiculos) {
        	System.out.println("Marca:" + veiculo.getMarca());
        	System.out.println("Modelo:" + veiculo.getModelo());
        	System.out.println("Ano:" + veiculo.getAno());
        	System.out.println("Valor da Diaria: " + veiculo.getValorDiaria());
        	System.out.println("Placa:" + veiculo.getMarca());
        	System.out.println("Valor do aluguel " + diasAluguel + veiculo.calcularAluguel(diasAluguel));
        	System.out.println("-----------------------------------");
        }
	}
}
