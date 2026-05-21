package avaliacao;

import java.util.ArrayList;

public class Revendedora {

	private ArrayList<Carro> carros;
	
	public Revendedora() {
	    carros = new ArrayList<>();
	}
	
	public void adicionarCarro(Carro carro) {
	    carros.add(carro);
	}
	
	public Carro buscarPorPlaca(String placa) {

	    for (Carro c : carros) {

	        if (c.getPlaca().equalsIgnoreCase(placa)) {
	            return c;
	        }
	    }
	    return null;
	}
	
	public Carro carroMaisCaro(int ano) {

	    Carro maisCaro = null;

	    for (Carro c : carros) {
	        if (c.getAno() == ano) {
	            if (maisCaro == null || c.getPreco() > maisCaro.getPreco()) {
	                maisCaro = c;
	            }
	        }
	    }

	    return maisCaro;
	}
	
	public ArrayList<Carro> buscaCarroPorMarcaPorPreco(String marca,double precoMin,double precoMax) {

	    ArrayList<Carro> resultado = new ArrayList<>();

	    for (Carro carro : carros) {
	        if (carro.getMarca().equalsIgnoreCase(marca) && carro.getPreco() >= precoMin && carro.getPreco() <= precoMax) {
	            resultado.add(carro);
	        }
	    }
	    return resultado;
	}
}
