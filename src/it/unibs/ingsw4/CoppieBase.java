package it.unibs.ingsw4;

import java.io.*;

import java.util.*;

import RetiView.Visualisazione;


public class CoppieBase implements Serializable{
	private Map<Nodo, Nodo>relazioni;// = new HashMap<>();
	
	public CoppieBase () {
		this.relazioni=new HashMap<>();
		//this.listCoppie=new ArrayList<>();
	}
	
	public Map<Nodo, Nodo> getRelazioni() {
		return relazioni;
	}
	
	public void setRelazioni(Map<Nodo, Nodo> relazioni) {
		this.relazioni = relazioni;
	}
	
	public boolean esisteCoppia(CoppiaBase c) {
		for(Map.Entry<Nodo, Nodo> copp: relazioni.entrySet()) {
			CoppiaBase coppia=new CoppiaBase(copp.getKey(),copp.getValue());
			if (coppia.stessaCoppia(c)) {
				return true;
			}
		}
		return false;
	}
	
	public boolean addCoppia(CoppiaBase c , Nodi nodi) {
		if((esisteCoppia(c)==true)||(c.coppiaValida(nodi)==false)) {
			
			System.out.println("coppia non ammessa");
			//Visualisazione.messaggioErrore();
			return false;
		}
		relazioni.put(c.getPartenza(), c.getArrivo());
		return true;
	}
	
	public void cancelCoppia(CoppiaBase c ) {
		if(esisteCoppia(c)==false) {
			//Visualisazione.messaggioErrore();
		}
		else {
			relazioni.remove(c.getPartenza(),c.getArrivo());
		}
	}
	
	public boolean relazioniTopologiaUguali(CoppieBase altraCoppie) {
		if(relazioni.size()!= altraCoppie.getRelazioni().size()) {
			//System.out.println("le due elementi di relazione hanno dimensioni diverse:sono diverse");
			return false;
		}
		for(Map.Entry<Nodo, Nodo> copp: relazioni.entrySet()) {
			CoppiaBase c = new CoppiaBase(copp.getKey(),copp.getValue());
		    if(altraCoppie.esisteCoppia(c)==false) {
			// System.out.println("le due rete non sono uguali");
			 return false;
			}
		}
		//System.out.println("le due rete sono uguali");
		return true;
		
	}

}
