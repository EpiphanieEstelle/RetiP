package it.unibs.ingsw4;

public class CoppiaPetriPriorita extends CoppiaPetri{// implements Relazione{
	
	private int priorita;
	private Nodo partenza;
	private Nodo arrivo;
	int peso;
	//private CoppiaPetri coppiaPN;
	
	public CoppiaPetriPriorita (Nodo partenza,Nodo arrivo, int peso, int priorita) {
		super(partenza , arrivo , peso);
		//this.coppiaPN=coppiaPN;
		this.priorita=priorita;
	}
	
	
	public int getPriorita() {
		return priorita;
	}


	public void setPriorita(int priorita) {
		this.priorita = priorita;
	}


/*	public CoppiaPetri getCoppiaPN() {
		return coppiaPN;
	}


	public void setCoppiaPN(CoppiaPetri coppiaPN) {
		this.coppiaPN = coppiaPN;
	}
*/

	public boolean stessaCoppiaPNP(CoppiaPetriPriorita c) {
		if((stessaCoppiaPN(c)==true)&&(c.getPriorita()==priorita)) {
			return true;
		}
		return false;
	}

}
