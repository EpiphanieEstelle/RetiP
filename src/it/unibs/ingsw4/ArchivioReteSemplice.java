package it.unibs.ingsw4;

import java.util.*;

public class ArchivioReteSemplice implements Archivio {
	
	private List<ReteSemplice>listaReteBase;
	
	public ArchivioReteSemplice() {
		this.listaReteBase=new ArrayList<>();
	}

	public List<ReteSemplice> getListaReteBase() {
		return listaReteBase;
	}

	public void setListaReteBase(List<ReteSemplice> listaReteBase) {
		this.listaReteBase = listaReteBase;
	}
	
	public void addReteBase(ReteSemplice rete) {
		if((esisteReteBase(rete))==true) {
			System.out.println("rete aggiunta non perche gia presente");
			return;
		}
		listaReteBase.add(rete);
		System.out.println("rete aggiunta corretamenta");
	}
	
	public boolean esisteReteBase(ReteSemplice reteCercata) {
		
		for(int i=0; i<listaReteBase.size(); i++) {
			ReteSemplice reteCorente = listaReteBase.get(i);
			if(reteCercata.stessaRete(reteCorente)) {
				System.out.println("la rete cercata è presente");
				return true;
			}
		}
		System.out.println("la rete cercata non è presente");
		return false;
	}

}
