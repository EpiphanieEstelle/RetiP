package it.unibs.ingsw4;
import java.util.*;
import java.io.*;

public class Coppia implements Serializable {
	
	/*private Nodo partenza;
	private Nodo arrivo;
	private int peso;
	private int priorita;
	private Coppia coppiaPN;
	
	
	public Coppia (Nodo partenza , Nodo arrivo) {
		this .partenza= partenza;
		this.arrivo=arrivo;
		
	}
	public Coppia(Nodo partenza,Nodo arrivo,int peso) {//pn
		this.partenza=partenza;
		this.arrivo=arrivo;
		this.peso=peso;
	}
	public Coppia (Coppia coppiaPN , int priorita) {
		this.coppiaPN=coppiaPN;
		this.priorita=priorita;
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
	
    public int getPeso() {//pn
		return peso;
	}
	public void setPeso(int peso) {//pn
		this.peso = peso;
	}
	
	public int getPriorita() {
		return priorita;
	}
	public void setPriorita(int priorita) {
		this.priorita = priorita;
	}
	public Coppia getCoppiaPN() {
		return coppiaPN;
	}
	public void setCoppiaPN(Coppia coppiaPN) {
		this.coppiaPN = coppiaPN;
	}
	
	public boolean coppiaValida(Nodi nodi ) {
		if((nodi.cercaNodo(partenza)== -1 || nodi.cercaNodo(arrivo)== -1)||(partenza.stessoTipoNodo(partenza, arrivo))) {
			return false;
		}
		
		return true;	
	}
	
	public boolean coppiaPNValida(Nodi nodi) {
		if((coppiaValida(nodi)==true)&&(prendiPosto().getMarcatura()>0)&&(peso>=0)){
			return true;
		}
		return false;
		
	}
	
	public boolean stessaCoppia(Coppia c) {
		if(partenza.nodiUguali(c.partenza) && arrivo.nodiUguali(c.arrivo)) {
			return true;
		}
		return false;
	}
	
	public boolean stessaCoppiaPN(Coppia c) {
		if((stessaCoppia(c)==true)&& (peso==c.getPeso()) && (prendiPosto().postoUguale(c.prendiPosto()))){
			return true;
		}
		return false;
	}
	
	public boolean stessaCoppiaPNP(Coppia c) {
		if((stessaCoppiaPN(c)==true)&&(c.getPriorita()==priorita)) {
			return true;
		}
		return false;
	}
	
	public Posto prendiPosto() {
		Posto p =null;
		if (partenza.ËUnPosto()) {
			//setPartenza(partenza);
		    //partenza= new Posto(getPartenza().getId());
			return (Posto) partenza;
		}
		if (arrivo.ËUnPosto()) {
			//arrivo= new Posto(getArrivo().getId());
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
			
	}*/
	
	

}
