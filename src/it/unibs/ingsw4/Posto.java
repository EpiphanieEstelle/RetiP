package it.unibs.ingsw4;

public class Posto extends Nodo {
	private String idP;
	private int marcatura;
	
	public Posto(String idP) {
		super(idP);
		this.idP = idP;
	}
	
	public Posto(String idP,int marcatura) {
		super(idP);
		this.idP=idP;
		this.marcatura=marcatura;
	}
	
	public String getIdP() {
		return idP;
	}

	public int getMarcatura() {
		return marcatura;
	}

	public void setMarcatura(int marcatura) {
		this.marcatura = marcatura;
	}
	
	public boolean postoUguale(Posto p) {
		if(marcatura==p.getMarcatura()) {
			return true;
		}
		return false;
	}
	
	

}
