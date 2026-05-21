package avaliacao;

import java.time.LocalDate;

public class AvaliacaoMain {

	public static void main(String[] args) {
		
		Carro c1 = new Carro("Volkswagen", "Gol", "FTX2A45", 2010, 21000, LocalDate.of(2024, 3, 14));
		Carro c2 = new Carro("Chevrolet", "Onix", "JKM9B12",2015, 38000, LocalDate.of(2024, 11, 29));
		Carro c3 = new Carro("Honda", "Civic", "LPR4C67", 2010, 34000, LocalDate.of(2023,6,7));
		Carro c4 = new Carro("Chevrolet", "Cruze", "QWE7D89", 2019, 79000, LocalDate.of(2025, 1, 18));
		Carro c5 = new Carro("Volkswagen", "Polo", "ZTR1F23", 2019, 58000, LocalDate.of(2024, 8, 25));
		
		Revendedora r1 = new Revendedora();
		r1.adicionarCarro(c5);
		r1.adicionarCarro(c4);
		r1.adicionarCarro(c3);
		r1.adicionarCarro(c2);
		r1.adicionarCarro(c1);
		
		System.out.println("\n=== CARROS ===");
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		System.out.println(c5);
		
		System.out.println("\n=== BUSCAR CARRO POR PLACA ===");

        System.out.println(r1.buscarPorPlaca("ABC1D23"));//NÃO TEM
        System.out.println(r1.buscarPorPlaca("JKM9B12"));
        System.out.println(r1.buscarPorPlaca("QWE7D89"));
        System.out.println(r1.buscarPorPlaca("ABC1D23"));//NÃO TEM
        System.out.println(r1.buscarPorPlaca("ZTR1F23"));
        
        System.out.println("\n=== CARRO MAIS CARO DE UM DETERMINADO ANO ===");

        System.out.println(r1.carroMaisCaro(2010));
        System.out.println(r1.carroMaisCaro(2019));
        System.out.println(r1.carroMaisCaro(2020));
        
        System.out.println("\n=== BUSCA CARRO DE UMA MARCA E DE UM INTERVALO DE PREÇO ===");

        System.out.println(r1.buscaCarroPorMarcaPorPreco("Volkswagen",20000,60000));
        System.out.println(r1.buscaCarroPorMarcaPorPreco("Volkswagen", 10000, 20000));
        
        System.out.println("\n=== PREÇO FUTURO ===");

        System.out.println("Gol: R$" + c1.calcularPrecoFuturo(2030));
        System.out.println("Onix: R$" + c2.calcularPrecoFuturo(2035));
        System.out.println("Cruze: R$" + c4.calcularPrecoFuturo(2040));
        
	}

}
