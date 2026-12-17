package br.com.autobomba.model;


public class Bico {
	
	
	
	private int numero;
	private String combustivel;
	private String BigDecimal;
	private String precoPorLitro;
	
	public Bico(int numero, String combustivel, String  BigDecimal) {
		
		this.numero = numero;
		this.combustivel = combustivel;
		
		this.BigDecimal = BigDecimal;
		
	}
	
	public Bico(int numero2, String combustivel2, java.math.BigDecimal bigDecimal2) {
		
	}

	public int getNumero() {
		return numero;
		
	}
	
	public String getCombustivel(){
		return combustivel;
		
	}
	
	public String getPrecoPorLitro() {
		return precoPorLitro;
		
	}
	
	public String getBigDercimal() {
		return BigDecimal;
		
	}
	
	public void exibirDados() {
		
		System.out.println( " Numero do bico. " + numero);
		System.out.println( " Combustivel. " + combustivel );
		System.out.println( " Preço por litro R$ " + precoPorLitro);
		
	}

}
