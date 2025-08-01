package it.unibs.ingsw4;

import java.util.ArrayList;
import java.util.List;

public class ArchivioRetePN  implements Archivio{
	
	private List<RetePN>listaRetePN;
	Rete rete;
	
	public ArchivioRetePN() {
		this.listaRetePN=new ArrayList<>();
	}

	public List<RetePN> getListaReteBase() {
		return listaRetePN;
	}

	public void setListaReteBase(List<RetePN> listaRetePN) {
		this.listaRetePN = listaRetePN;
	}
	
	public void addRetePN(RetePN rete) {
		if((esisteRetePN(rete))==true) {
			System.out.println("rete non aggiunta perche gia presente");
			return;
		}
		listaRetePN.add(rete);
		System.out.println("rete aggiunta corretamenta");
	}
	
	public boolean esisteRetePN(RetePN reteCercata) {
		
		for(int i=0; i<listaRetePN.size(); i++) {
			RetePN reteCorente = listaRetePN.get(i);
			if(reteCercata.stessaPN(reteCorente)) {
				System.out.println("la rete cercata è presente");
				return true;
			}
		}
		System.out.println("la rete cercata non è presente");
		return false;
	}


}
