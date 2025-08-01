package it.unibs.ingsw4;

import java.util.ArrayList;
import java.util.List;

public class ArchivioPNP implements Archivio {
	
	private List<RetePNP>listaRetePNP;
	
	public ArchivioPNP() {
		this.listaRetePNP=new ArrayList<>();
	}

	public List<RetePNP> getListaRetePNP() {
		return listaRetePNP;
	}

	public void setListaRetePNP(List<RetePNP> listaRetePNP) {
		this.listaRetePNP = listaRetePNP;
	}
	
	

}
