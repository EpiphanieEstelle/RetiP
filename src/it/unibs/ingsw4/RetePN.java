package it.unibs.ingsw4;

public class RetePN implements Rete{
	//private ReteSemplice reteBase;
	private CoppiePetri relazioniPN;
	
	public RetePN(CoppiePetri relazioniPN) {
		this.relazioniPN=relazioniPN;
	}


	public CoppiePetri getRelazioniPN() {
		return relazioniPN;
	}

	public void setRelazioniPN(CoppiePetri relazioniPN) {
		this.relazioniPN = relazioniPN;
	}
	
	public boolean stessaPN(RetePN rete) {
		for(int i=0; i< relazioniPN.getListCoppie().size();i++) {
			CoppiaPetri c = relazioniPN.getListCoppie().get(i);
			if(rete.getRelazioniPN().esisteCoppiaPN(c)==false) {
				//System.out.println("rete pn diverse");
				return false;
			}
		}
		return true;
	}
	
	
	/*public Coppie transizioniAbilitate(ReteSemplice reteB) {
		Transizioni listTransizioni = reteB.getTransizioni();
		Visualisazione.visualizzaLista(listTransizioni);
		Coppie relazioniAbil =new Coppie();
		Visualisazione.visualizzaListalist(listTransizioni.getNodi());
		if(reteB.getRelazioniDiFlusso().ètransizioneAbilitata(reteB)==true) {
			//System.out.println("liste delle relazioni con transizione abilitate");
				relazioniAbil.addCoppiaPN(ti.getRelazioni().getListCoppie().get(i));
			}
			
		}
		return relazioniAbil;
	}
	
	//public void avviaSimulazione() {
		
		
	//}*/
	
	
	

	
	
	
	
	
	

}
