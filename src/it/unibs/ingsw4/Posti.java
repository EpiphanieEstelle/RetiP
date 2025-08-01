package it.unibs.ingsw4;
import java.io.*;
import java.util.*;

public class Posti extends Nodi implements Serializable {
	
 public List<Posto>posti;
 
 public Posti() {
	 this.posti=new ArrayList<>();
 }

public List<Posto> getPosti() {
	return posti;
}

public void setPosti(List<Posto> posti) {
	this.posti = posti;
}
 
 
 
}

