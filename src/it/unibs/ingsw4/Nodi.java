package it.unibs.ingsw4;
import java.util.*;
import java.io.*;

public class Nodi implements Serializable {
	private List<Nodo>nodi;
	
	public Nodi() {
		this.nodi=new ArrayList<>();
	}
	public List<Nodo> getNodi() {
		return nodi;
	}
	
	public void setListaNodi(List<Nodo> listaNodi) {
		this.nodi=nodi;
	}
	
	public List<Nodo> addNodo(Nodo n ){
		nodi.add(n);
	    return nodi;
	}
	
	public void removeNodo(int i, Posti posti){
		nodi.remove(i);
		posti.getPosti().remove(i);
	}
	
	public boolean listVuota() {
		if(nodi.isEmpty()) {
			return true;
		}
		return false;
	}
	
	
	public int cercaNodo(Nodo n) {
		int i;
		for(Nodo nod : this.nodi) {
			if(nod.nodiUguali(n) == true) {
				i=this.nodi.indexOf(nod);
				//System.out.println("nodo presente al posto: " + i);
				return i;
			}
		}
		
		return -1;
	}
	
	public boolean listaNodiUguali(Nodi listaNodi) {
		if(nodi.size()!=listaNodi.getNodi().size()) {
			//System.out.println("liste di dimenzioni diverse");
			return false;
		}
			return true;
	}
	
	



}
