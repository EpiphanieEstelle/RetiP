package it.unibs.ingsw4;

import java.util.ArrayList;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CoppiePetri {
	private CoppieBase coppieB;
	private List<CoppiaPetri>listCoppie;
	
	public CoppiePetri () {
		//super(relazioni);
		this.listCoppie=new ArrayList<>();
	}

	public List<CoppiaPetri> getListCoppie() {
		return listCoppie;
	}

	public void setListCoppie(List<CoppiaPetri> listCoppie) {
		this.listCoppie = listCoppie;
	}
	
	public void addCoppiaPN(CoppiaPetri c) {
		listCoppie.add(c);
		
		
	}
	
	/*public boolean esisteCoppiaPN(Coppia c) {//pn
		for(Map.Entry<Nodo, Nodo> copp: coppieB.getRelazioni().entrySet()) {
			 CoppiaBase coppia=new CoppiaBase(copp.getKey(),copp.getValue());
			 CoppiaPetri coppiaPN=new CoppiaPetri(coppia.getPartenza(),coppia.getArrivo(),coppia.getPeso());
			 if(coppiaPN.stessaCoppiaPN(c)==false) {
				 return false;
			 }
		}
		return true;
	}*/
	
	public boolean esisteCoppiaPN(CoppiaPetri c) {
		for(int i= 0; i<listCoppie.size();i++) {
			CoppiaPetri ci = listCoppie.get(i);
			if(ci.stessaCoppiaPN(c)==false) {
				//System.out.println("non esiste questa coppia");
				return false;
			}
		}
		return true;
	}

}
