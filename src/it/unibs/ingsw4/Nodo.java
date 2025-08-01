package it.unibs.ingsw4;
import java.io.*;

public class Nodo implements Serializable {
	
	private static final String PREFISSO_POSTO="P";
	private static final String PREFISSO_TRANSIZIONE="T";
	private String id;
	
	public Nodo(String id) {
		this.id=id;
	}
	
	public String getId() {
		return id;
	}
	
	public boolean nodiUguali(Nodo n) {
		if (id.equalsIgnoreCase(n.getId())) {
			return true;
		}
		return false;
	}
	
	public boolean ËUnPosto() {
		if(id.toUpperCase().startsWith(PREFISSO_POSTO)) {
			return true;
		}
		return false;
	}
	
	public boolean ËUnaTransizione() {
		if(id.toUpperCase().startsWith(PREFISSO_TRANSIZIONE)) {
			return true;
		}
		return false;
	}
	
	public boolean stessoTipoNodo(Nodo n1,Nodo n2) {
		if((n1.ËUnaTransizione()&&n2.ËUnaTransizione()) ){
			//System.out.println("tutti i due nodi sono dello stesso tippo");	
			return true;
		}
		if((n1.ËUnPosto()&&n2.ËUnPosto())){
			//System.out.println("tutti i due nodi sono dello stesso tippo");	
			return true;
		}
		return false;	
	}

	
	
}
