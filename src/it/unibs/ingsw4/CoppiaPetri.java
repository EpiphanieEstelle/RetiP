package it.unibs.ingsw4;

public class CoppiaPetri extends CoppiaBase {//implements Relazione {
	/* in questa classe per evitare pezzo di codice duplicato, potteva farsi che coppiaPetri abbia un riferimento a coppia 
	 * e aggiungere solo un attributto in piu peso 
	 **/
	//private CoppiaBase coppiaB;
	private Nodo partenza;
	private Nodo arrivo;
	private int peso;
	
	public CoppiaPetri(Nodo partenza,Nodo arrivo,int peso) {
		super (partenza , arrivo);
		this.partenza=partenza;
		this.arrivo=arrivo;
		this.peso=peso;
	}
	
	public Nodo getPartenza() {
		return partenza;
	}

	public void setPartenza(Nodo partenza) {
		this.partenza = partenza;
	}

	public Nodo getArrivo() {
		return arrivo;
	}

	public void setArrivo(Nodo arrivo) {
		this.arrivo = arrivo;
	}
	
    public int getPeso() {
		return peso;
	}
	public void setPeso(int peso) {
		this.peso = peso;
	}
	
	/*public CoppiaBase getCoppiaB() {
		return coppiaB;
	}

	public void setCoppiaB(CoppiaBase coppiaB) {
		this.coppiaB = coppiaB;
	}*/

	public boolean coppiaPNValida(Nodi nodi) {
		if((coppiaValida(nodi)==true)&&(prendiPosto().getMarcatura()>0)&&(peso>=0)){
			return true;
		}
		return false;
		
	}
	public boolean stessaCoppiaPN(CoppiaPetri c) {
		if((stessaCoppia(c)==true)&& (peso==c.getPeso()) && (prendiPosto().postoUguale(c.prendiPosto()))){
			return true;
		}
		return false;
	}
	

}
