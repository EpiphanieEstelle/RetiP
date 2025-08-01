package it.unibs.ingsw4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CoppiePetriPriorita {
	private List<CoppiaPetriPriorita>listCoppie;
	
	public CoppiePetriPriorita () {
		this.listCoppie=new ArrayList<>();
	}

	public List<CoppiaPetriPriorita> getListCoppie() {
		return listCoppie;
	}

	public void setListCoppie(List<CoppiaPetriPriorita> listCoppie) {
		this.listCoppie = listCoppie;
	}
	
	public boolean esisteCoppiaPNP(CoppiaPetriPriorita c) {
		for(int i= 0; i<listCoppie.size();i++) {
			CoppiaPetriPriorita ci = listCoppie.get(i);
			if(ci.stessaCoppiaPNP(c)==false) {
				//System.out.println("non esiste questa coppia");
				return false;
			}
		}
		return true;
	}
	

}
