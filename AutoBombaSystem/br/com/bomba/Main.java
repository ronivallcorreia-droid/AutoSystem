package br.com.bomba;

import java.math.BigDecimal;

import br.com.autobomba.model.Bico;
import br.com.autobomba.model.Bomba;


public class Main {
	
	
	
	public static void main(String[] args) {
		
		
		var bomba1 = new Bomba (1, " Fabricar Exemplos: ");
		bomba1.exibirDados();
		
		Bico bico1 = new Bico (1," Gasolina comun: ",  new BigDecimal(6.29));
		
		Bico bico2 = new Bico(2, " Gasolina Aditivada ", new BigDecimal(6.49) );
		 
		 bomba1.adicionarBico(bico1);
		 bomba1.adicionarBico(bico2);
		 
		 System.out.println( " ====== SICTEMA AUTOBOMBA ======");
		 bomba1.exibirDados();
		
		
		
		
	}

	
}
