package it.unibs.ingsw4;

import java.util.*;

import RetiView.Visualisazione;

public class OperazioneSuCoppiePN {
	//nuovo
	private RetePN rete;
	//private CoppiePetri cPN;

	  public OperazioneSuCoppiePN (RetePN rete) {
		//this.cPN = cPN;
		this.rete=rete;
	}
	  public OperazioneSuCoppiePN () {
			//this.cPN = cPN;
			this.rete=rete;
		}


	public List<CoppiaPetri> getCoppiePredecessori(Transizione t) {
		  List<CoppiaPetri> relazioniConPre=new ArrayList<>();
		  CoppiePetri cPN = rete.getRelazioniPN();
		  for(int i= 0; i<cPN.getListCoppie().size(); i++) {
			//for(int i=0; i<cPN.getListCoppie().size(); i++) {
				CoppiaPetri c= cPN.getListCoppie().get(i);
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
	  
	  
	  
	  public List<CoppiaPetri> getCoppieSucccessori(Transizione t) {
		  List<CoppiaPetri> relazioniConSucc=new ArrayList<>();
		  CoppiePetri cPN = rete.getRelazioniPN();
		  //for(int j=0; j)
		    //for (int i = 0; i<cPN.getListCoppie().size(); i++) {
			for(int i=0; i<cPN.getListCoppie().size(); i++) {
				CoppiaPetri c= cPN.getListCoppie().get(i);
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
		  List<CoppiaPetri> coppie = rete.getRelazioniPN().getListCoppie();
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
	  
	  
	  public List<CoppiaPetri> transizioniAbilitate(){
		  
		  List<CoppiaPetri> coppieAbil= new ArrayList<>();	
		  List<CoppiaPetri> coppie = rete.getRelazioniPN().getListCoppie();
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
				  CoppiaPetri c1= getCoppiePredecessori(t).get(j);
				  //if(t.nodiUguali(c1.prendiTransizione())) {
				  if(tus.contains(t)==false) {
					  tus.add(t);
			       Posto p = c1.prendiPosto();
			       if(p.getMarcatura()>= c1.getPeso()&&c1.getPartenza().ËUnPosto()) {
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
	  
	  
	/*  public List<CoppiaPetri> transizioniAbilitate(Transizione t) {
		  List<CoppiaPetri> coppieAbil= new ArrayList<>();	
		  List<CoppiaPetri> coppieP= getCoppiePredecessori(t);
		 // System.out.println("LISTA COPPIE PREDECESSORE/n");
		 // Visualisazione.visualizzaCoppiePNList(coppieP);
			for(int i=0; i<coppieP.size();i++) {
				CoppiaPetri c =coppieP.get(i);
				if(c.prendiPosto().getMarcatura()<c.getPeso()) {
					//System.out.println("la marcatura vale"+c.prendiPosto().getMarcatura());
					//System.out.println("il peso vale "+ c.getPeso());
					//System.out.println("la transizione non Ë abilitata");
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
		}*/
	  
	 public void scataTransizione(Transizione t){
		  List<CoppiaPetri> coppie=rete.getRelazioniPN().getListCoppie();
		  if(this.transizioniAbilitate()!=null) {
			  for(int i=0; i<getCoppiePredecessori(t).size(); i++) {
				  CoppiaPetri cP=getCoppiePredecessori(t).get(i);
				  Posto p=cP.prendiPosto();
				  p.setMarcatura((cP.prendiPosto().getMarcatura() - cP.getPeso()));
				 // System.out.println("marcatura ppred dopo sim"+p.getMarcatura());
				  for(int j=0; j<coppie.size(); j++) {
					  CoppiaPetri c=coppie.get(j);
					  Posto pR = c.prendiPosto();
				     if(p.nodiUguali(pR)) {
						pR.setMarcatura(p.getMarcatura());
		             }  
				   }
			  }
			  
			     for(int k=0; k< getCoppieSucccessori(t).size();k++) {
			    	 CoppiaPetri cS= getCoppieSucccessori(t).get(k);
					 Posto p1=cS.prendiPosto(); 
					 p1.setMarcatura((p1.getMarcatura() + cS.getPeso()));
					// System.out.println("marcatura psucc dopo sim"+p1.getMarcatura());
					  for(int j=0; j<coppie.size(); j++) {
						  CoppiaPetri c=coppie.get(j);
						  Posto pRs = c.prendiPosto();
					     if(p1.nodiUguali(pRs)) {
							pRs.setMarcatura(p1.getMarcatura());
			             }  
			           } 
			     
			     }
		         
		  }
		    
	  }
	 
	 /* public void scataTransizione(Transizione t) {
		  CoppiePetri cPN = rete.getRelazioniPN();
		  List<CoppiaPetri> coppieP= getCoppiePredecessori(t);//t);
		  List<CoppiaPetri> coppieS= getCoppieSucccessori(t);//t);
			if(transizioniAbilitate(t)!=null) {
				for(int i=0; i<coppieP.size();i++) {
					CoppiaPetri cP =coppieP.get(i);
					Posto p=cP.prendiPosto();
					//if(coppieP)
					p.setMarcatura((cP.prendiPosto().getMarcatura() - cP.getPeso()));
					for(int j=0; j<cPN.getListCoppie().size();j++) {
						CoppiaPetri c=cPN.getListCoppie().get(j);
						Posto pS = c.prendiPosto();
						if(pS.nodiUguali(p)) {
							pS.setMarcatura(p.getMarcatura());
						}
						
					}
				}
				for(int i=0; i<coppieS.size();i++) {
					CoppiaPetri cS =coppieS.get(i);
					Posto p=cS.prendiPosto();
					cS.prendiPosto().setMarcatura((cS.prendiPosto().getMarcatura()+cS.getPeso()));	
					for(int j=0; j<cPN.getListCoppie().size();j++) {
						CoppiaPetri c=cPN.getListCoppie().get(j);
						Posto pS= c.prendiPosto();
						if(pS.nodiUguali(p)) {
							pS.setMarcatura(p.getMarcatura());
						}
						
					}
				}
			}
			else {
			//System.out.println("BLOCCO CRITICO : transizione non abilitata");
			return;
			}
	  }*/

	/*  public List<CoppiaPetri> esisteTransAbil() {
		  CoppiePetri cPN = rete.getRelazioniPN();
		  List<CoppiaPetri>listCoppieAbil= new ArrayList<>();
		  Nodi transAbil=new Nodi();
		 // CoppiePetri cPN = new CoppiePetri();
		  for(int i=0; i<cPN.getListCoppie().size();i++) {
			  CoppiaPetri c = cPN.getListCoppie().get(i);
			  Transizione t=c.prendiTransizione();
			  if((transizioniAbilitate()!=null)&&(transAbil.cercaNodo(t)==-1)) {
				 // System.out.println("CI SONO TRANS ABIL");
					transAbil.addNodo(t);
					listCoppieAbil.add(c);  
			   }
			  if(transizioniAbilitate()==null) {
				 // System.out.println("NON CI SONO TRANSI ABIL");
				  return null;
				//  Visualisazione.messaggioErrore();
			  }
			 }
		 // System.out.println("TRANSIZIONE");
		  //Visualisazione.visualizzaCoppiePNList(listCoppieAbil);
		  return listCoppieAbil;	
	  }*/
	


	//}

	  
}
