package it.unibs.ingsw4;

import java.io.*;

public class CoppiaBase implements Serializable{
	
	private Nodo partenza;
	private Nodo arrivo;
	
	public CoppiaBase (Nodo partenza , Nodo arrivo) {
		this .partenza= partenza;
		this.arrivo=arrivo;
		
	}
	
	public Nodo getPartenza() {
		return partenza;
	}

	public void setPartenza(Nodo partenza) {
		this.partenza = partenza;
	}

	public Nodo getArrivo() {
		return arrivo;
	}

	public void setArrivo(Nodo arrivo) {
		this.arrivo = arrivo;
	}
	
	public boolean coppiaValida(Nodi nodi ) {
		if((nodi.cercaNodo(partenza)== -1 || nodi.cercaNodo(arrivo)== -1)||(partenza.stessoTipoNodo(partenza, arrivo))) {
			return false;
		}
		
		return true;	
	}
	
	public boolean stessaCoppia(CoppiaBase c) {
		if(partenza.nodiUguali(c.partenza) && arrivo.nodiUguali(c.arrivo)) {
			return true;
		}
		return false;
	}
	
	public Posto prendiPosto() {
		Posto p =null;
		if (partenza.ËUnPosto()) {
			//= new Posto(getPartenza().getId());
			return (Posto) partenza;
		}
		if (arrivo.ËUnPosto()) {
			//p= new Posto(getArrivo().getId());
			return (Posto) arrivo;
		}
		return p;
			
	}
	
	public Transizione prendiTransizione() {
		Transizione t =null;
		if (partenza.ËUnaTransizione()) {
			//= new Posto(getPartenza().getId());
			return (Transizione) partenza;
		}
		if (arrivo.ËUnaTransizione()) {
			//p= new Posto(getArrivo().getId());
			return (Transizione) arrivo;
		}
		return t;
	}
	
	

}
