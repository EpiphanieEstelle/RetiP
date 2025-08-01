package it.unibs.ingsw4;
import java.util.*;

import RetiView.Visualisazione;

import java.io.*;

public class Coppie implements Serializable{
	
	
	/*private static final int PRIORITA_MIN = 1;
	private HashMap<Nodo, Nodo>relazioni;// = new HashMap<>();
	private List<Coppia>listCoppie;//pn
	
	/*public Coppie (List<Coppia>listCoppia) {
		this.listCoppie=new ArrayList<>();
	}*/
	
	/*public Coppie () {
		this.relazioni=new HashMap<>();
		this.listCoppie=new ArrayList<>();
	}
	
	public List<Coppia> getListCoppie() {
		return listCoppie;
	}


	public void setListCoppie(List<Coppia> listCoppie) {
		this.listCoppie = listCoppie;
	}

	public HashMap<Nodo, Nodo> getRelazioni() {
		return relazioni;
	}

	public void setRelazioni(HashMap<Nodo, Nodo> relazioni) {
		this.relazioni = relazioni;
	}


	public boolean esisteCoppia(Coppia c) {
		for(Map.Entry<Nodo, Nodo> copp: relazioni.entrySet()) {
			Coppia coppia=new Coppia(copp.getKey(),copp.getValue());
			if (coppia.stessaCoppia(c)) {
				return true;
			}
		}
		return false;
	}
	
	public boolean esisteCoppiaPN(Coppia c) {//pn
		for(Map.Entry<Nodo, Nodo> copp: relazioni.entrySet()) {
			 Coppia coppia=new Coppia(copp.getKey(),copp.getValue());
			 Coppia coppiaPN=new Coppia(coppia.getPartenza(),coppia.getArrivo(),coppia.getPeso());
			 if(coppiaPN.stessaCoppiaPN(c)==false) {
				 return false;
			 }
		}
		return true;
	}
	
	public boolean esisteCoppiaPNP(Coppia c) {
		for(int i= 0; i<listCoppie.size();i++) {
			Coppia ci = listCoppie.get(i);
			if(ci.stessaCoppiaPNP(c)==false) {
				System.out.println("non esiste questa coppia");
				return false;
			}
		}
		return true;
	}
	
	public boolean addCoppia(Coppia c , Nodi nodi) {
		if((esisteCoppia(c)==true)||(c.coppiaValida(nodi)==false)) {
			
			System.out.println("coppia non ammessa");
			//Visualisazione.messaggioErrore();
			return false;
		}
		relazioni.put(c.getPartenza(), c.getArrivo());
		return true;
	}
	
	public void addCoppiaPN(Coppia c) {
		listCoppie.add(c);
		
	}
	
	public void cancelCoppia(Coppia c ) {
		if(esisteCoppia(c)==false) {
			Visualisazione.messaggioErrore();
		}
		else {
			relazioni.remove(c.getPartenza(),c.getArrivo());
		}
	}

	
	public boolean relazioniTopologiaUguali(Coppie altraCoppie) {
		if(relazioni.size()!= altraCoppie.getRelazioni().size()) {
			System.out.println("le due elementi di relazione hanno dimensioni diverse:sono diverse");
			return false;
		}
		for(Map.Entry<Nodo, Nodo> copp: relazioni.entrySet()) {
			Coppia c = new Coppia(copp.getKey(),copp.getValue());
		    if(altraCoppie.esisteCoppia(c)==false) {
			 System.out.println("le due rete non sono uguali");
			 return false;
			}
		}
		System.out.println("le due rete sono uguali");
		return true;
		
	}
	
  
  public List<Coppia> getCoppiePredecessori(Transizione t) {
	  List<Coppia> relazioniConPre=new ArrayList<>();
		for(int i=0; i<this.listCoppie.size(); i++) {
			Coppia c= this.listCoppie.get(i);
			if((c.getArrivo().nodiUguali(t))){
				
				/*System.out.println("POSTI PREDECESSORI DI"+t.getId());
				 Visualisazione.visualizzaPosto(c.prendiPosto());*/
			    /* relazioniConPre.add(c);
				}
			//System.out.println("LISTA COPPIA PREDECESSORI DI"+t.getId());
			// Visualisazione.visualizzaCoppiaPN(c);
			}
		
		return relazioniConPre; 
  }
  
  public List<Coppia> getCoppieSucccessori(Transizione t) {
	  List<Coppia> relazioniConSucc=new ArrayList<>();
		for(int i=0; i<this.listCoppie.size(); i++) {
			Coppia c= this.listCoppie.get(i);
			if((c.getPartenza().nodiUguali(t))){
				 /*System.out.println("relazioni con succesori di"+t.getId());
				Visualisazione.visualizzaPosto(c.prendiPosto());*/
			   /*  relazioniConSucc.add(c);
				}
				
			// System.out.println("relazioni con succesori di t"+t.getId());
			// Visualisazione.visualizzaCoppiaPN(c);
			
		}
		return relazioniConSucc; 
  }
  
  public List<Coppia> transizioniAbilitate(Transizione t) {
	  List<Coppia> coppieAbil= new ArrayList<>();	
	  List<Coppia> coppieP= getCoppiePredecessori(t);
	  System.out.println("LISTA COPPIE PREDECESSORE/n");
	  Visualisazione.visualizzaCoppiePNList(coppieP);
		for(int i=0; i<coppieP.size();i++) {
			Coppia c =coppieP.get(i);
			if(c.prendiPosto().getMarcatura()<c.getPeso()) {
				System.out.println("la marcatura vale"+c.prendiPosto().getMarcatura());
				System.out.println("il peso vale "+ c.getPeso());
				System.out.println("la transizione non è abilitata");
				//coppieAbil=coppieAbil;
				return null;
				//coppieAbil.add(c);
		   }
			/*else{
				coppieAbil.add(c);
			}*/
			//return coppieAbil;
	/*	}
		//System.out.println("ci sono transizioni abil per t");
		System.out.println("LISTA COPPIE ABILITATE");
		Visualisazione.visualizzaCoppiePNList(coppieAbil);
		return  coppieAbil;
	}
 
  public void scataTransizione(Transizione t) {
	  List<Coppia> coppieP= getCoppiePredecessori(t);
	  List<Coppia> coppieS= getCoppieSucccessori(t);
		if(transizioniAbilitate(t)!=null) {
			for(int i=0; i<coppieP.size();i++) {
				Coppia cP =coppieP.get(i);
				cP.prendiPosto().setMarcatura((cP.prendiPosto().getMarcatura() - cP.getPeso()));
			}
			for(int i=0; i<coppieS.size();i++) {
				Coppia cS =coppieS.get(i);
				//System.out.println("marcatura corente "+cS.prendiPosto().getMarcatura());
				//System.out.println("peso della relazione"+cS.getPeso());
				cS.prendiPosto().setMarcatura((cS.prendiPosto().getMarcatura()+cS.getPeso()));
				//System.out.println("nuova marcatura"+cS.prendiPosto().getMarcatura());
				//System.out.println("successore numero "+i);
				
			}
		}
		else {
		//System.out.println("BLOCCO CRITICO : transizione non abilitata");
		return;
		}
  }

  public List<Coppia> esisteTransAbil() {
	  List<Coppia>listCoppieAbil= new ArrayList<>();
	  Nodi transAbil=new Nodi();
	  for(int i=0; i<listCoppie.size();i++) {
		  Coppia c = listCoppie.get(i);
		  Transizione t=c.prendiTransizione();
		  if((transizioniAbilitate(t)!=null)&&(transAbil.cercaNodo(t)==-1)) {
				transAbil.addNodo(t);
				listCoppieAbil.add(c);  
		   }
		  if(transizioniAbilitate(t)==null) {
			  return null;
			//  Visualisazione.messaggioErrore();
		  }
		 }
	  return listCoppieAbil;	
  }
  public int cercaPrioritaALta() {
	  List<Coppia> coppieAbil =esisteTransAbil();
	  int priorita = PRIORITA_MIN;
	  for(int i=0;i<coppieAbil.size();i++) {
		  Coppia c=coppieAbil.get(i);
		  if(c.getPriorita()>=priorita) {
			  priorita=c.getPriorita();
		  }
	  }
	 return priorita;
  }
  
  public List<Coppia> CoppiePrioritaAlta() {
	  List<Coppia>coppieAbilP=new ArrayList<>();
	  List<Coppia> coppieAbil =esisteTransAbil();
	  Visualisazione.visualizzaCoppiePNPList(coppieAbil);
	  int priorita = cercaPrioritaALta();
	  for(int i=0;i<coppieAbil.size();i++) {
		  Coppia c=coppieAbil.get(i);
		  if(c.getPriorita()== priorita) {
			  coppieAbilP.add(c);
			 // System.out.println("num coppie abilitate"+coppieAbilP.size());
		  }
	  }
	  return coppieAbilP;
  }*/


}
