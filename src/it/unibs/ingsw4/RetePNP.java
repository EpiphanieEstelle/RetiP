package it.unibs.ingsw4;

public class RetePNP implements Rete{
	//private RetePN rete;
	private CoppiePetriPriorita coppie;
	
	public RetePNP(CoppiePetriPriorita coppie/*,RetePN rete*/) {
		this.coppie = coppie;
		//this.rete=rete;
	}

	public CoppiePetriPriorita getCoppie() {
		return coppie;
	}

	public void setCoppie(CoppiePetriPriorita coppie) {
		this.coppie = coppie;
	}
	
	/*public RetePN getRete() {
		return rete;
	}

	public void setRete(RetePN rete) {
		this.rete = rete;
	}*/

	public boolean stessaRetePNP(RetePNP rete){
		for(int i=0; i< rete.getCoppie().getListCoppie().size();i++) {
			CoppiaPetriPriorita c = rete.getCoppie().getListCoppie().get(i);
			if(coppie.esisteCoppiaPNP(c)==false) {
				//System.out.println("rete pnp diverse");
				return false;
			}
		}
		return true;
	}

}
