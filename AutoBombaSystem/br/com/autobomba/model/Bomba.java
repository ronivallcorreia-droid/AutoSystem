package br.com.autobomba.model;

import java.util.ArrayList;
import java.util.List;

public class Bomba {
	
	private int numero;
	private String fabricante;
	private String status;
	
	private List <Bico> bicos;
	
	
	public Bomba (int numero, String fabricante){
		
		this.numero = numero;
		this.fabricante = fabricante;
		this.status = " DISPONIVEL ";
		
		this.bicos = new ArrayList<Bico>();
	}
	
	public int getNumero() {
		return numero;
	}
	
	public String getFabricante() {
		return fabricante;
		
	}
	
	public String getStatus() {
		return status;
		
	}
	
	public void setNumero(int numero) {
		this.numero = numero;
	}
	
	public void setFabricante( String fabricante) {
		this.fabricante = fabricante;
		
	}
	
	public void setStatus( String status) {
		this.status = status;
	}
	
	public void exibirDados() {
		
		System.out.println( " Numero da bomba " + numero );
		System.out.println( " Fabricante " + fabricante); 
		System.out.println( " Status " + status );
		
		System.out.println(" Quantidade de bicos " + bicos.size());
		
		for (Bico bico : bicos) {
			System.out.println(" --------------------------------------------- ");
			bico.exibirDados();
		}
		
	}

	public void adicionarBico(Bico bico1) {
		
		
	}

}
