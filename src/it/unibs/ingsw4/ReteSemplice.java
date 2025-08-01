package it.unibs.ingsw4;
import java.io.*;
import java.util.*;

public class ReteSemplice implements Serializable {
	private Transizioni transizioni;
	public Posti posti;
	private CoppieBase relazioniDiFlusso;
	private Nodi listaNodi;
	private Nodi nodiConnessi;
	
	public ReteSemplice(Transizioni transizioni,Posti posti,CoppieBase relazioniDiFlusso,Nodi listaNodi,Nodi nodiConnessi) {
		this.posti=posti;
		this.transizioni=transizioni;
		this.relazioniDiFlusso=relazioniDiFlusso;
		this.nodiConnessi=nodiConnessi;
		this.listaNodi=listaNodi;
	}
	public ReteSemplice() {
		
	}
	
	public Transizioni getTransizioni() {
		return transizioni;
	}

	public void setTransizioni(Transizioni transizioni) {
		this.transizioni = transizioni;
	}

	public Posti getPosti() {
		return posti;
	}

	public void setPosti(Posti posti) {
		this.posti = posti;
	}
	
	public CoppieBase getRelazioniDiFlusso() {
		return relazioniDiFlusso;
	}

	public void setRelazioniDiFlusso(CoppieBase relazioniDiFlusso) {
		this.relazioniDiFlusso = relazioniDiFlusso;
	}
	
	public Nodi getNodiConnessi() {
		return nodiConnessi;
	}
	
	public Nodi getListaNodi() {
		return listaNodi;
	}
	
	public  boolean reteCoretta() {
		if (posti.listVuota()|| transizioni.listVuota()) {
			//System.out.println("le liste non devonno essere vuote");
			return false;
		}
		if(listaNodi.listaNodiUguali(nodiConnessi)==false) {
			//System.out.println("tutti i nodi devonno essere connessi");
			return false;
		}
		return true;
	}
	
	public boolean stessaRete(ReteSemplice altraRete) {
		if(relazioniDiFlusso.relazioniTopologiaUguali(altraRete.getRelazioniDiFlusso())==true) {
			//System.out.println("e la staessa");
			return true;
		}
		return false;
	}

}

