package it.unibs.ingsw4;

public class Transizione extends Nodo {
	
	private String idT;
	
	public Transizione (String idT) {
		super(idT);
		this.idT=idT;
	}

	public String getIdT() {
		return idT;
	}

	public void setIdT(String idT) {
		this.idT = idT;
	}
	
	
	
	
/*public void addCoppiePredecessori() {
		
		for(int i=0; i<relazioni.getListCoppie().size(); i++) {
			Coppia c= relazioni.getListCoppie().get(i);
			if((c.getArrivo().èUnaTransizione())&& (successori.cercaNodo(c.getPartenza())==-1)) {
			this.predecessori.addNodo(c.getPartenza());
			relazioniConPre.addCoppiaPN(c);
			Visualisazione.visualizzaLista(predecessori);
			Visualisazione.visualizzaCoppiaPN(c);
			}
			predESucc.addCoppiaPN(c);
			
		}
		
	}
	
	
	public void addCoppieSuccessori() {
		//for(int i=0; i<relazioni.getListCoppie().size();i++) {
			//Coppia c= relazioni.getListCoppie().get(i);
		for(int i=0; i<relazioni.getListCoppie().size(); i++) {
			Coppia c= relazioni.getListCoppie().get(i);
			if((c.getPartenza().èUnaTransizione()&&(predecessori.cercaNodo(c.getArrivo()))==-1)) {
				successori.addNodo(c.getArrivo());
			    relazioniConSuc.addCoppiaPN(c);	
			}
			succEPred.addCoppiaPN(c);
		}
	}
	
	public boolean ètransizioneAbilitata() {
		addCoppiePredecessori();
		//Transizione t=(Transizione) reteB.getTransizioni().getNodi();
		//for(int i=0; i<reteB.getTransizioni().getNodi().size();i++) {
			//Transizione t= (Transizione) reteB.getTransizioni().getNodi().get(i);
			//Coppie coppie =t.getRelazioniConPre();
			for(int j=0;j<relazioniConPre.getListCoppie().size();j++) {
				Coppia c =relazioniConPre.getListCoppie().get(j);
				if(c.getMarcaturaIniziale()<= c.getPeso()) {
					System.out.println("la transizione non èabilitata");
					return false;
			    }
			}
		
		return true;
	}
	
	public void scataTransizione() {
		addCoppiePredecessori();
		addCoppieSuccessori();
		
		if(ètransizioneAbilitata()==true) {
			for(int i=0; i<relazioniConPre.getListCoppie().size();i++) {
				Coppia cP =relazioniConPre.getListCoppie().get(i);
				System.out.println("nuova marcatura");
				cP.setMarcaturaIniziale(cP.getMarcaturaIniziale() - cP.getPeso());
			}
			for(int i=0; i<relazioniConSuc.getListCoppie().size();i++) {
				Coppia cS =relazioniConPre.getListCoppie().get(i);
				cS.setMarcaturaIniziale(cS.getMarcaturaIniziale() + cS.getPeso());
			}
			for(int i=0; i<succEPred.getListCoppie().size();i++) {
				Coppia cPS=predESucc.getListCoppie().get(i);
				Coppia cSP=succEPred.getListCoppie().get(i);
				cSP.setMarcaturaIniziale(cSP.getMarcaturaIniziale()-cPS.getPeso()+ cSP.getPeso());
			}
		}
		System.out.println("BLOCCO CRITICO : transizione non abilitata");
		
		
	}*/
	
	

	

}
