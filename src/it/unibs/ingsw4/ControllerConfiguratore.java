package it.unibs.ingsw4;

import java.util.Map;

import RetiDB1.ServizioRetePN;
import RetiDB1.ServizioRetePNP;
import RetiDB1.ServizioRetteBase;
import RetiView.Visualisazione;
import it.unibs.fp.mylib.InputDati;
import it.unibs.fp.mylib.MyMenu;

public class ControllerConfiguratore {
	
	private final static String DATI="Deve essere una stringa";
	private final static String MARCATURA_INIZIALE="insrire la marcatura iniziale associato al posto";
	private final static String MESS_PRIORITA="inserire la priorita della relazione";
	private final static int PRIORITA=1;
	private static final int MARCATURA_DEFAULT = 0;
	private final static int VALORE_PESO_DEFAULT=1;
	private final static String PESO_RELAZIONE="inserire il peso associato alla relazione flusso";
	private final static String PREFFISSO_POSTO="P";
	private final static String PREFFISSO_TRANSIZIONE="T";
	private final static String ID_TRANSIZIONE="INSERISCI UN NUMERO ASSOCIATO ALLA TRANSIZIONE";
	private final static String ID_POSTO="INSERISCI UN NUMERO ASSOCIATO AL POSTO";
	private final static String PROSSEGUIRE="VOUI PROSSEGUIRE";
	private final static String CONFIGURATORE="OPERAZIONE DEL CONFIGURATORE";
	private final static String RETI_BASE="CREAZIONE DI UNA RETE BASE";
	private final static String RETI_PN="CREAZIONE DI UNA RETE DI PETRI";
	private final static String RETI_PNP="CREAZIONE DI UNA RETE DI PETRI CON PRIORITA";
	private final static String NODO="INSERIRE UN PREFFISSO INIZIANDO CON P PER POSTO OPPUREINIZIANDO CON T PER TRANSIZIONE";
	private final static String PRIMO_PASSO="Scegli una rete base da cui iniziore";
	
	private final static String []VOCI_CONFIGURATORE= new String[] {
			"CREARE RETE BASE",
			"CREARE RETE DI PETRI",
			"CREARE RETE DI PETRI CON PRIORITA"		
	};
	

	private final static String[]VOCI_PN=new String[] {
		//"scegli una rete base da cui iniziare",
		"associa un peso e marcatura iniziale",
		"salva rete PN",
		"visualizza una rete PN",
		//"crea rete di petri con priorita",
		//"avvia simulazione PNP"
	};
	
	private final static String[]VOCI_PNP=new String[] {
			//"scegli una rete di PN da cui partire",
			"dare priorita ad ogni relazione della PN ",
			"salva la rete PNP",
			"visualizzare la rete PNP"
			
	};
	
	private final static String[] VOCI =new String [] {
			"Aggiungi posto",
			"Aggiungi transizione",
			"crea relazioni di flusso",
			"salva rete N",
			"visualizza una rete N"
	};
	
	// nuovi agguinti
		public static void funzionalitaConfiguratore(ArchivioReteSemplice archivioReteBase, ArchivioRetePN archivioPN) {
			
			MyMenu menuConfiguratore = new MyMenu(CONFIGURATORE,VOCI_CONFIGURATORE);
			int scelta=0;
			ReteSemplice reteBase =new ReteSemplice();
					do {
				scelta=menuConfiguratore.scegli();
				switch(scelta) {
				case 1:
					creaReteBase(archivioReteBase);
					break;
				case 2:
					creaRetePN(archivioPN);
					break;
				case 3:
					 creaRetePNP();
					 break;
				}	
				
			}while(scelta!=0);	
		}
		
		public static void creaReteBase(ArchivioReteSemplice archivioReteBase) {
			
			MyMenu menu =new MyMenu(RETI_BASE , VOCI);
			Posti posti = new Posti();
			Transizioni transizioni=new Transizioni();
			Nodi nodi = new Nodi();
			Nodi nodiConnessi=new Nodi();
			CoppieBase relazioniFlusso = new CoppieBase();
			ReteSemplice rete= new ReteSemplice(transizioni,posti,relazioniFlusso,nodi,nodiConnessi);
			//ArchivioReteSemplice archivioReteBase= new ArchivioReteSemplice();
			int scelta = 0;
			do {
				 scelta=menu.scegli();
			
			     switch(scelta) {
			      case 1:
				   posti= agguingiNuovoPosto( posti, nodi);  
				   rete.setPosti(posti);
			         break;
			     
			      case 2:
			    	transizioni= agguingiNuovaTransizione(transizioni, nodi);
			    	rete.setTransizioni(transizioni);
			    	 
			    	  break;
			      case 3:
			    	relazioniFlusso= agguingiNuovaRelazioneFlusso(relazioniFlusso, nodi,nodiConnessi);
			    	 rete.setRelazioniDiFlusso(relazioniFlusso);
			    	
			    	  break;
			      case 4:
			    	 ServizioRetteBase.salvataggio(rete, archivioReteBase);  //salvataggio(rete,archivioReteBase);
			    	  break;
			      case 5:
			    	   ServizioRetteBase.caricaRete(rete) ;//caricaRete(rete);
			    	  break;
			    	  
			  }
		  }while (scelta!=0);

		}
		
		public static void creaRetePN(ArchivioRetePN archivioPN) {
			MyMenu menu= new MyMenu(RETI_PN , VOCI_PN);
		    ReteSemplice reteBase =new ReteSemplice();
		    CoppiePetri relazioniPN=null;
		   // Coppie relazioniPNP=null;
			int peso = VALORE_PESO_DEFAULT;
			//int priorita = 1;
		    RetePN rete= new RetePN(relazioniPN/*,reteBase*/);
		  //  RetePNP retePNP =new RetePNP(relazioniPNP/*,rete*/);
		    
		    reteBase=ServizioRetteBase.caricaRete(reteBase);
			int scelta = 0;
			do {
				 scelta=menu.scegli();
			     switch(scelta) {
			     /* case 1:
			    	 reteBase=caricaRete(reteBase);
			    	
			    	  break;*/
			      case 1:
			    	relazioniPN=associaPesiEMarcatura(reteBase,peso,relazioniPN);
			    	rete.setRelazioniPN(relazioniPN);
			    	
			    	  break;
			      case 2:
			    	  // rete = new RetePN(reteBase, peso,marcaturaIniziale);
			    	  ServizioRetePN.salvaSuCSV(rete ,archivioPN);
			    	  //salvaPN(rete);
			    	  break;
			      case 3:
			    	 ServizioRetePN.caricaRetePNCSV();
			    	  break;
			     }
			}while(scelta!=0);
		}
		public static void creaRetePNP() {
			MyMenu menu = new MyMenu(RETI_PNP ,VOCI_PNP);
			 CoppiePetriPriorita relazioniPNP=null;
			 CoppiePetri relazioniPN=null;
			  RetePN retePN=new RetePN(relazioniPN);
			  // RetePN retePN =caricaRetePNCSV();
			   RetePNP retePNP =new RetePNP(relazioniPNP/*,rete*/);
			   retePN =ServizioRetePN.caricaRetePNCSV();
			  int scelta =0;
			  do {
				  scelta=menu.scegli();
				  switch(scelta) {
				   /* case 1: 
				    	 retePN =ServizioRetePN.caricaRetePNCSV();
					  break;*/
				    case 1: 
					  relazioniPNP=associaPriorita(retePN,PRIORITA);
					  retePNP.setCoppie(relazioniPNP);
					 // retePNP.stessaRetePNP(retePNP);
					  break;
				    case 2:
				    	ServizioRetePNP.salvaPNPCSV(retePNP);
				    	break;
				    case 3 :
				    	ServizioRetePNP.caricaRetePNPCSV();
				    	break;
				    	
				    
				  }
			  }while (scelta!=0);
		}
		public static String inserisciDati() {
			String cred = InputDati.leggiStringa(DATI);
			return cred;
		}
		
		public static Transizione creaTransizione() {
			String idT=PREFFISSO_TRANSIZIONE + InputDati.leggiInteroPositivo(ID_TRANSIZIONE);
			Transizione t = new Transizione(idT);
			return t ;
		}
		
		public static Transizioni agguingiNuovaTransizione(Transizioni listTransizione, Nodi nodi) {
			
			do {
			     Transizione t= creaTransizione();
			     if(listTransizione.cercaNodo(t) != -1) {
			    	 Visualisazione.messaggioDoppione();
			    	 continue;
			     }
			      listTransizione.addNodo(t);
			     // listTransizione//pn2
			     // System.out.println(listTransizione.getTransizioni());
			      nodi.addNodo(t);
			   }while (InputDati.yesOrNo(PROSSEGUIRE));
			//nou Visualisazione.visualizzaLista(listTransizione);
			return listTransizione;
		}
		
		
		public static Posto creaPosto() {
			String idP=PREFFISSO_POSTO + InputDati.leggiInteroPositivo(ID_POSTO);
			Posto p = new Posto(idP);
			return p;
		}

		
		public static Posti agguingiNuovoPosto(Posti posti, Nodi nodi) {
			
			do {
				Posto p =creaPosto();
			 if(posti.cercaNodo(p)!=-1) {
				Visualisazione.messaggioDoppione();
				continue;
			 }
			 posti.addNodo(p);
			 nodi.addNodo(p);
			}while(InputDati.yesOrNo(PROSSEGUIRE));
			// nou Visualisazione.visualizzaLista(posti);
			// nou Visualisazione.visualizzaLista(nodi);
		return posti;
		}
		
		public static Nodo creaNodo() {
		    String id =InputDati.leggiStringaNonVuota(NODO);
		    if (id.toUpperCase().startsWith(PREFFISSO_POSTO)==false && id.toUpperCase().startsWith(PREFFISSO_TRANSIZIONE)==false) {
		    	//Visualisazione.messaggioErrore();
		    	System.out.println("deve inizioare con t o p");
		    	return null;
		    }
		    if(id.length()!= 2 || !Character.isDigit(id.charAt(1))) {
		    	//Visualisazione.messaggioErrore();
		    	System.out.println("deve contenere due carateri");
		    	return null;
		    }
		    Nodo n=new Nodo(id);
			return n;
		}
		
		public static Nodo creaNodoId(String id) {
			Nodo n=new Nodo(id);
			return n;
		}
		
		public static Nodo prendiNodi(String id , int m) {
			if(creaNodoId(id).ËUnPosto()==true) {
				Posto p= new Posto(id ,m);
				//Visualisazione.visualizzaPosto(p);
				return p;
			}
			if(creaNodoId(id).ËUnaTransizione()==true) {
			   Transizione t= new Transizione(id);
			  // System.out.println(t.getIdT());
			   return t;
			}
			return null;
		}
		
		
		
		public static CoppiaBase creaCoppia() {
			Nodo partenza =creaNodo();
			Nodo  arrivo =creaNodo();
			CoppiaBase c =new CoppiaBase(partenza , arrivo);
			return c;
		}
		
		public static CoppieBase agguingiNuovaRelazioneFlusso(CoppieBase coppie, Nodi nodi, Nodi nodiConnessi) {
			
			do {
				CoppiaBase c= creaCoppia();
				if( c.getPartenza() == null || c.getArrivo() == null) {
				   System.out.println("Cannot pass null pointer as Partenza or Arrivo");
				   continue;
				}
				if(coppie.addCoppia(c, nodi)) {
					
				  if(nodiConnessi.cercaNodo(c.getPartenza())==-1) {
				    nodiConnessi.addNodo(c.getPartenza());
				  }
				  if(nodiConnessi.cercaNodo(c.getArrivo())==-1) {
				    nodiConnessi.addNodo(c.getArrivo());
				  }
				}
			}while(InputDati.yesOrNo(PROSSEGUIRE));
			Visualisazione.visualizzaCoppie(coppie);
			//nou System.out.println("LISTA NODI CONNESSI");
			//nou Visualisazione.visualizzaLista(nodiConnessi);
			return coppie;
			
		}
		
		

		public static CoppiePetri associaPesiEMarcatura(ReteSemplice rete,int peso,CoppiePetri coppie) {
			coppie=new CoppiePetri();
			Posti postiM=new Posti();
			Posto pM=null;
			int marcatura = MARCATURA_DEFAULT;
			
		  for(Map.Entry<Nodo, Nodo> copp: rete.getRelazioniDiFlusso().getRelazioni().entrySet()) {
			CoppiaBase c = new CoppiaBase(copp.getKey(),copp.getValue());
			Visualisazione.visualizzaCoppia(c);
			peso=InputDati.leggiInteroPositivo(PESO_RELAZIONE);
			 if (c.getPartenza().ËUnPosto()) {
			   Posto p= new Posto(c.getPartenza().getId());
			   
				if((postiM.cercaNodo(p)==-1)){
				   marcatura=InputDati.leggiInteroNonNegativo(MARCATURA_INIZIALE);
				  //nouvo System.out.println(marcatura);
				   pM=new Posto(p.getId(),marcatura);
				 //  System.out.println("la marcatura del posto "+pM.getId()+ " Ë :" + marcatura);
				  // Visualisazione.visualizzaPosto(pM);
				   postiM.addNodo(pM); 
				 //  Coppia cPN=new Coppia(pM,c.getArrivo(),peso);
				 //  coppie.getListCoppie().add(cPN); 
				}
				 CoppiaPetri cPN=new CoppiaPetri(pM,c.getArrivo(),peso);
				// System.out.println("la marcatura del posto "+pM.getId()+ " Ë :" + marcatura);
				  coppie.getListCoppie().add(cPN); 
				  // Visualisazione.visualizzaCoppiaPN(cPN);
				  // System.out.println(cPN.prendiPosto().getMarcatura());
			 }
			 if (c.getArrivo().ËUnPosto()) {
				Posto p= new Posto(c.getArrivo().getId());
				
				  if((postiM.cercaNodo(p)==-1)){
					marcatura=InputDati.leggiInteroNonNegativo(MARCATURA_INIZIALE);
			        // c.prendiPosto().setMarcatura(marcaturaIniziale);
					//07.23 System.out.println(marcatura);
					 pM=new Posto(p.getId(),marcatura);
					 System.out.println("la marcatura del posto "+pM.getId()+ " Ë :" + marcatura);
					 postiM.addNodo(pM); 
					// Coppia cPN=new Coppia(c.getPartenza(),pM,peso);
					 // coppie.getListCoppie().add(cPN); 
				  }
				  CoppiaPetri cPN=new CoppiaPetri(c.getPartenza(),pM,peso);
				  System.out.println("la marcatura del posto "+pM.getId()+ " Ë :" + marcatura);
				  coppie.getListCoppie().add(cPN); 
				 // Visualisazione.visualizzaCoppiaPN(cPN);
				 // System.out.println(cPN.prendiPosto().getMarcatura());
			 }
		  }
			System.out.println("la lista delle coppie pn");
			Visualisazione.visualizzaCoppiePNList(coppie.getListCoppie());
			return coppie ;
			
		}
		 public static CoppiePetriPriorita associaPriorita(RetePN rete , int priorita) {
			   CoppiePetriPriorita coppiePNP= new CoppiePetriPriorita();
			   for(int i=0;i<rete.getRelazioniPN().getListCoppie().size();i++) {
				   CoppiaPetri ci =rete.getRelazioniPN().getListCoppie().get(i);
				   priorita = InputDati.leggiInteroPositivo(MESS_PRIORITA);
				   CoppiaPetriPriorita coppiaPNP=new CoppiaPetriPriorita(ci.getPartenza(),ci.getArrivo(),ci.getPeso(),priorita);
				  //07,23 System.out.println(priorita);
				  //07.23 Visualisazione.visualizzaCoppiaPNP(coppiaPNP);
				   //coppiePNP.addCoppiaPN(coppiaPNP);
				   coppiePNP.getListCoppie().add(coppiaPNP);
			   }
			   Visualisazione.visualizzaCoppiePNPList(coppiePNP.getListCoppie());
			   System.out.println("numero di coppie"+ coppiePNP.getListCoppie().size());
			   return coppiePNP; 
		   }

}
