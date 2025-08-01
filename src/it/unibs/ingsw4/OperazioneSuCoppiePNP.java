package it.unibs.ingsw4;

import java.util.*;

import RetiView.Visualisazione;
import it.unibs.fp.mylib.InputDati;

public class OperazioneSuCoppiePNP {
	private static final int PRIORITA_MIN = 1;
	
	private RetePNP rete;
	
	
	public OperazioneSuCoppiePNP(RetePNP rete) {
		super();
		this.rete = rete;
	}

	//private OperazioneSuCoppiePN op;
	
	/*  public List<CoppiaPetriPriorita> esisteTransAbil() {
		  CoppiePetriPriorita cPNP = rete.getCoppie();
		  List<CoppiaPetriPriorita>listCoppieAbil= new ArrayList<>();
		  Nodi transAbil=new Nodi();
		 // CoppiePetri cPN = new CoppiePetri();
		  for(int i=0; i<cPNP.getListCoppie().size();i++) {
			  CoppiaPetriPriorita c = cPNP.getListCoppie().get(i);
			  Transizione t=c.prendiTransizione();
			  if((transizioniAbilitate(t)!=null)&&(transAbil.cercaNodo(t)==-1)) {
				 // System.out.println("CI SONO TRANS ABIL");
					transAbil.addNodo(t);
					listCoppieAbil.add(c);  
			   }
			  if(transizioniAbilitate(t)==null) {
				  System.out.println("NON CI SONO TRANSI ABIL");
				  return null;
				//  Visualisazione.messaggioErrore();
			  }
			 }
		 // System.out.println("TRANSIZIONE");
		  //Visualisazione.visualizzaCoppiePNList(listCoppieAbil);
		  return listCoppieAbil;	
	  }
	  public List<CoppiaPetriPriorita> transizioniAbilitate(Transizione t) {
		  List<CoppiaPetriPriorita> coppieAbil= new ArrayList<>();	
		  List<CoppiaPetriPriorita> coppieP= getCoppiePredecessori(t);
		 // System.out.println("LISTA COPPIE PREDECESSORE/n");
		  //Visualisazione.visualizzaCoppiePNList(coppieP);
			for(int i=0; i<coppieP.size();i++) {
				CoppiaPetriPriorita c =coppieP.get(i);
				if(c.prendiPosto().getMarcatura()<c.getPeso()) {
					//System.out.println("la marcatura vale"+c.prendiPosto().getMarcatura());
					//System.out.println("il peso vale "+ c.getPeso());
					//System.out.println("la transizione non è abilitata");
					//coppieAbil=coppieAbil;
					return null;
					//coppieAbil.add(c);
			   }
				else{
					coppieAbil.add(c);
				}
				//return coppieAbil;
			}
			//System.out.println("ci sono transizioni abil per t");
			//System.out.println("LISTA COPPIE ABILITATE");
			//Visualisazione.visualizzaCoppiePNList(coppieAbil);
			return  coppieAbil;
		}
	  public List<CoppiaPetriPriorita> getCoppiePredecessori(Transizione t) {
		  List<CoppiaPetriPriorita> relazioniConPre=new ArrayList<>();
		  CoppiePetriPriorita cPNP = rete.getCoppie();
			for(int i=0; i<cPNP.getListCoppie().size(); i++) {
				CoppiaPetriPriorita c= cPNP.getListCoppie().get(i);
				if((c.getArrivo().nodiUguali(t))){
					
					//System.out.println("POSTI PREDECESSORI DI"+t.getId());
					// Visualisazione.visualizzaPosto(c.prendiPosto());
				     relazioniConPre.add(c);
					}
				//System.out.println("LISTA COPPIA PREDECESSORI DI"+t.getId());
				// Visualisazione.visualizzaCoppiaPN(c);
				}
			
			return relazioniConPre; 
	  }
	  
	  
	  
	  public List<CoppiaPetriPriorita> getCoppieSucccessori(Transizione t) {
		  List<CoppiaPetriPriorita> relazioniConSucc=new ArrayList<>();
		  CoppiePetriPriorita cPNP = rete.getCoppie();
			for(int i=0; i<cPNP.getListCoppie().size(); i++) {
				CoppiaPetriPriorita c= cPNP.getListCoppie().get(i);
				if((c.getPartenza().nodiUguali(t))){
					// System.out.println("relazioni con succesori di"+t.getId());
					//Visualisazione.visualizzaPosto(c.prendiPosto());
				     relazioniConSucc.add(c);
					}
					
				// System.out.println("relazioni con succesori di t"+t.getId());
				// Visualisazione.visualizzaCoppiaPN(c);
				
			}
			return relazioniConSucc; 
	  }
	  

	  public void scataTransizione(Transizione t) {
		  CoppiePetriPriorita cPNP = rete.getCoppie();
		  List<CoppiaPetriPriorita> coppieP= getCoppiePredecessori(t);
		  List<CoppiaPetriPriorita> coppieS= getCoppieSucccessori(t);
			if(transizioniAbilitate()!=null) {
				for(int i=0; i<coppieP.size();i++) {
					CoppiaPetriPriorita cP =coppieP.get(i);
					Posto p = cP.prendiPosto();
					p.setMarcatura((cP.prendiPosto().getMarcatura() - cP.getPeso()));
					for(int j=0; j<cPNP.getListCoppie().size();j++) {
						CoppiaPetri c=cPNP.getListCoppie().get(j);
						Posto pS = c.prendiPosto();
						if(pS.nodiUguali(p)) {
							pS.setMarcatura(p.getMarcatura());
						}
						
					}
				}
				for(int i=0; i<coppieS.size();i++) {
					CoppiaPetriPriorita cS =coppieS.get(i);
					Posto p = cS.prendiPosto();
					p.setMarcatura((cS.prendiPosto().getMarcatura()+cS.getPeso()));
					for(int j=0; j<cPNP.getListCoppie().size();j++) {
						CoppiaPetri c=cPNP.getListCoppie().get(j);
						Posto pS = c.prendiPosto();
						if(pS.nodiUguali(p)) {
							pS.setMarcatura(p.getMarcatura());
						}
						
					}

					//System.out.println("nuova marcatura"+cS.prendiPosto().getMarcatura());
					//System.out.println("successore numero "+i);
					
				}
			}
			else {
			//System.out.println("BLOCCO CRITICO : transizione non abilitata");
			return;
			}
	  }*/
	
	public List<CoppiaPetriPriorita> getCoppiePredecessori(Transizione t) {
		  List<CoppiaPetriPriorita> relazioniConPre=new ArrayList<>();
		  CoppiePetriPriorita cPNP = rete.getCoppie();
		  for(int i= 0; i<cPNP.getListCoppie().size(); i++) {
			//for(int i=0; i<cPN.getListCoppie().size(); i++) {
				CoppiaPetriPriorita c= cPNP.getListCoppie().get(i);
				//Transizione t=c.prendiTransizione();
				//for(int j= 0; j<cPN.getListCoppie().size(); j++) {
				 if((c.getArrivo().nodiUguali(t))){
					
					//System.out.println("POSTI PREDECESSORI DI"+t.getId());
					// Visualisazione.visualizzaPosto(c.prendiPosto());
				     relazioniConPre.add(c);
					}
				//System.out.println("LISTA COPPIA PREDECESSORI DI"+t.getId());
				// Visualisazione.visualizzaCoppiaPN(c);
				}
		 // }
			
			return relazioniConPre; 
	  }
	  
	  
	  
	  public List<CoppiaPetriPriorita> getCoppieSucccessori(Transizione t) {
		  List<CoppiaPetriPriorita> relazioniConSucc=new ArrayList<>();
		  CoppiePetriPriorita cPNP = rete.getCoppie();
		  //for(int j=0; j)
		    //for (int i = 0; i<cPN.getListCoppie().size(); i++) {
			for(int i=0; i<cPNP.getListCoppie().size(); i++) {
				CoppiaPetriPriorita c= cPNP.getListCoppie().get(i);
				//Transizione t=c.prendiTransizione();
				//for(int j= 0; j<cPN.getListCoppie().size(); j++) {
				 if((c.getPartenza().nodiUguali(t))){
					// System.out.println("relazioni con succesori di"+t.getId());
					//Visualisazione.visualizzaPosto(c.prendiPosto());
				     relazioniConSucc.add(c);
					}
					
				// System.out.println("relazioni con succesori di t"+t.getId());
				// Visualisazione.visualizzaCoppiaPN(c);
				
			//}
		    }
			return relazioniConSucc; 
	  }
	  
	public Transizioni listaTransizioni() {
		  List<CoppiaPetriPriorita> coppie = rete.getCoppie().getListCoppie();
		  Transizioni ti = new Transizioni();
		  int dimTran=0;
		  for (int i=0; i<coppie.size(); i++) {
			  CoppiaPetri c = coppie.get(i);
			  Transizione t=c.prendiTransizione();
			  if(ti.cercaNodo(t)==-1) {
				  ti.addNodo(t);
				  dimTran++;
			  }
		  }
		 // System.out.println("ciaooooooooooooooo dimaTran" + dimTran);
		  return ti;
	  }
	  
	  
	  public List<CoppiaPetriPriorita> transizioniAbilitate(){
		  
		  List<CoppiaPetriPriorita> coppieAbil= new ArrayList<>();	
		  List<CoppiaPetriPriorita> coppie = rete.getCoppie().getListCoppie();
		  int dimAbil=0;
		  List <Transizione> tus = new ArrayList<>();
		 // System.out.println("ciaooooooooooooooo dimabil" + dimAbil);
		 /* for (int i=0; i<coppie.size(); i++) {
			  CoppiaPetri c = coppie.get(i);
			  Transizione t=c.prendiTransizione();
			  if(ti.cercaNodo(t)!=-1) {
				  ti.addNodo(t);
			  */
		  
		  for (int i=0; i<listaTransizioni().getNodi().size(); i++) {
			  Transizione t = (Transizione) listaTransizioni().getNodi().get(i);
			  //tus.add(t);
			 // if(tus.contains(t)==false) {
				 // tus.add(t);
			  for(int j=0; j<getCoppiePredecessori(t).size(); j++) {
				  CoppiaPetriPriorita c1= getCoppiePredecessori(t).get(j);
				  //if(t.nodiUguali(c1.prendiTransizione())) {
				  if(tus.contains(t)==false) {
					  tus.add(t);
			       Posto p = c1.prendiPosto();
			       if(p.getMarcatura()>= c1.getPeso()&&c1.getPartenza().èUnPosto()&&p.getMarcatura()>=c1.getPriorita()) {
			    	  if(coppieAbil.contains(c1)==false) {
				         coppieAbil.add(c1);
				         dimAbil++;
			       }
			       }  
			  }
		  
		  }
		  }
		 // System.out.println("ciaooooooooooooooo dimabil" + dimAbil);
		  if(dimAbil==0) {
			    return null;
		  }

		  
		  return coppieAbil;
	  }
	  
	  public void scataTransizione(Transizione t){
		  List<CoppiaPetriPriorita> coppie=rete.getCoppie().getListCoppie();
		  if(this.transizioniAbilitate()!=null) {
			  for(int i=0; i<getCoppiePredecessori(t).size(); i++) {
				  CoppiaPetriPriorita cP=getCoppiePredecessori(t).get(i);
				  Posto p=cP.prendiPosto();
				  p.setMarcatura((cP.prendiPosto().getMarcatura() - cP.getPeso()));
				 // System.out.println("marcatura ppred dopo sim"+p.getMarcatura());
				  for(int j=0; j<coppie.size(); j++) {
					  CoppiaPetriPriorita c=coppie.get(j);
					  Posto pR = c.prendiPosto();
				     if(p.nodiUguali(pR)) {
						pR.setMarcatura(p.getMarcatura());
		             }  
				   }
			  }
			  
			     for(int k=0; k< getCoppieSucccessori(t).size();k++) {
			    	 CoppiaPetriPriorita cS= getCoppieSucccessori(t).get(k);
					 Posto p1=cS.prendiPosto(); 
					 p1.setMarcatura((p1.getMarcatura() + cS.getPeso()));
					// System.out.println("marcatura psucc dopo sim"+p1.getMarcatura());
					  for(int j=0; j<coppie.size(); j++) {
						  CoppiaPetriPriorita c=coppie.get(j);
						  Posto pRs = c.prendiPosto();
					     if(p1.nodiUguali(pRs)) {
							pRs.setMarcatura(p1.getMarcatura());
			             }  
			           } 
			     
			     }
		         
		  }
		    
	  }
	  
	
	  public int cercaPrioritaALta() {
	     // OperazioneSuCoppiePN op=new OperazioneSuCoppiePN();
		  //System.out.println(" pnp");
		 List<CoppiaPetriPriorita> coppieAbil= transizioniAbilitate();//esisteTransAbil();
		 // List<CoppiaPetriPriorita>coppie=rete.getCoppie().getListCoppie();
		 // CoppiePetriPriorita cPNP = (CoppiePetriPriorita) coppieAbil;
		   int priorita = PRIORITA_MIN;
		  for(int i=0;i<coppieAbil.size();i++) {
			  CoppiaPetriPriorita c= coppieAbil.get(i);
			 // CoppiaPetriPriorita c =coppie.get(i);
			  if(c.getPriorita()>=priorita) {
				  priorita=c.getPriorita();
			  }
		  }
		 return priorita;
	  }
	  
	  public List<CoppiaPetriPriorita> CoppiePrioritaAlta() {
		  List<CoppiaPetriPriorita>coppieAbilP=new ArrayList<>();
		 // OperazioneSuCoppiePN op=new OperazioneSuCoppiePN();
		  List<CoppiaPetriPriorita> coppieAbil =transizioniAbilitate();//esisteTransAbil();
		  //System.out.println("LIST TRANSIZIONE ABIL");
		 // Visualisazione.visualizzaCoppiePNPList(coppieAbil);//8
		  //int priorita = cercaPrioritaALta();
		  if(coppieAbil!= null) {
		   for(int i=0;i<coppieAbil.size();i++) {
			  CoppiaPetriPriorita c=(CoppiaPetriPriorita)coppieAbil.get(i);
			  if(c.getPriorita()== cercaPrioritaALta()) {
				  coppieAbilP.add(c);
				//  coppieAbil =(CoppiePetriPriorita)coppieAbil;
				 // System.out.println("num coppie abilitate"+coppieAbilP.size());
			  }
		   
		  }
		  return coppieAbilP;
	  }
		  else {
			  return null;
		  }


	}

	 

}
