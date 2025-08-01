package it.unibs.ingsw4;

import java.io.*;
import java.util.*;
import RetiDB1.*;
import RetiView.*;
import it.unibs.fp.mylib.*;

public class RetiController {
	private final static String CREDENZIALE_ERRATE="CREDENZIALE ERRATE";
	private final static String DATI="Deve essere una stringa";
	private final static String USERNAME="INSERISCE IL USERNAME";
	private final static String PASSWORD="INSERISCI LA PASSWORD";
	private final static String MARCATURA_INIZIALE="insrire la marcatura iniziale associato al posto";
	private final static String MESS_PRIORITA="inserire la priorita della relazione";
	private final static int PRIORITA=1;
	private static final int MARCATURA_DEFAULT = 0;
	private final static int VALORE_PESO_DEFAULT=1;
	private final static String PESO_RELAZIONE="inserire il peso associato alla relazione flusso";
	private  final static String MSG_NO_CAST = "ATTENZIONE PROBLEMI CON IL CAST";
	private  final static String MSG_OK_FILE = "CARICAMENTO DA FILE EFFETTUATO";
	private  final static String MSG_NO_FILE = "NON POSSO CARICARE DA FILE: ESEGUO CREAZIONE DA ZERO";
	private final static String NOMEFILERETI="archivioReteBase.txt";
	private final static String FILE="inserire il numero assocciato al file";
	private final static String PREFFISSO_POSTO="P";
	private final static String PREFFISSO_TRANSIZIONE="T";
	private final static String ID_TRANSIZIONE="INSERISCI UN NUMERO ASSOCIATO ALLA TRANSIZIONE";
	private final static String ID_POSTO="INSERISCI UN NUMERO ASSOCIATO AL POSTO";
	private final static String PROSSEGUIRE="VOUI PROSSEGUIRE";
	private final static String LOGIN="LOGIN";
	private final static String CONFIGURATORE="OPERAZIONE DEL CONFIGURATORE";
	private final static String FRUITORE="OPERAZIONE FRUITORE";
	private final static String RETI ="LE DIVERSE TIPI DI RETE";
	private final static String RETI_BASE="CREAZIONE DI UNA RETE BASE";
	private final static String RETI_PN="CREAZIONE DI UNA RETE DI PETRI";
	private final static String RETI_PNP="CREAZIONE DI UNA RETE DI PETRI CON PRIORITA";
	private final static String AVVIA_SIM="AVVIA SIMULAZIONE";
	private final static String NODO="INSERIRE UN PREFFISSO INIZIANDO CON P PER POSTO OPPUREINIZIANDO CON T PER TRANSIZIONE";
	private final static String PRIMO_PASSO="Scegli una rete base da cui iniziore";
	private final static String RETI_SALVATE="VILIZUALIZZAZIONE RETE SALAVATE";
//	private final static String DOPPIONE="ATTENZIONE ELEMENTO GIA INSERITO ...NON AMESSO";
	
	/*07.23private final static String[] VOCI =new String [] {
			"Aggiungi posto",
			"Aggiungi transizione",
			"crea relazioni di flusso",
			"salva rete N",
			"visualizza una rete N"
	};
	*/
	/*private final static String []VOCI_PRINCIPALE= new String [] {
			"CREARE RETE BASE",
			"CREARE RETE DI PETRI",
			"AVVIA SIMULAZIONE RETE DI PETRI",
			"CREARE RETE DI PETRI CON PRIORITA",
			"AVVIA SIMULAZIONE RETE DI PETRI CON PRIORITA",
			"VISUALIZZA DIVERSE  RETE SALVATE"
	};
	*/
	//nuovi aggiunti
	/* 07.23 private final static String []VOCI_CONFIGURATORE= new String[] {
			"CREARE RETE BASE",
			"CREARE RETE DI PETRI",
			"CREARE RETE DI PETRI CON PRIORITA"		
	};
	*/
	//nuovi aggiunti
	/*07.23private final static String []VOCI_FRUITORE = new String[] {
		"AVVIA SIMULAZIONE RETE DI PETRI",
		"AVVIA SIMULAZZIONE RETE DI PETRI CON PRIORITA",
		"VISUALIZZA DIVERSE RETE SALVATE"
	};
	*/
	//nuovi aggiunti
	private final static String []VOCI_INIZIALE= new String[] {
		"CONFIGURATORE",
		"FRUITORE"
	};
	
	
	/*07.23private final static String[]VOCI_PN=new String[] {
		//"scegli una rete base da cui iniziare",
		"associa un peso e marcatura iniziale",
		"salva rete PN",
		"visualizza una rete PN",
		//"crea rete di petri con priorita",
		//"avvia simulazione PNP"
	};
	*/
	/*07.23private final static String[]VOCI_PNP=new String[] {
			//"scegli una rete di PN da cui partire",
			"dare priorita ad ogni relazione della PN ",
			"salva la rete PNP",
			"visualizzare la rete PNP"
			
	};
	*/
	/*private final static String[]VOCI_RETE_SALVATE=new String[] {
			"visualizza rete base",
			"visualizza rete di petri",
			"visualizza rete di petri con priorita"
	};
	*/
	private Visualisazione visualizza;
	private ControllerConfiguratore configuratore;
	private ControllerFruitore fruitore;
	private Archivi archivi ;
	
	public RetiController(Visualisazione visualizza,ControllerConfiguratore configuratore ,ControllerFruitore fruitore, Archivi archivi) {

		this.visualizza = visualizza;
		this.archivi = archivi;
		this.configuratore=configuratore;
		this.fruitore=fruitore;
	}

	public Visualisazione getVisualizza() {
		return visualizza;
	}

	public void setVisualizza(Visualisazione visualizza) {
		this.visualizza = visualizza;
	}


	public Archivi getArchivi() {
		return archivi;
	}

	public void setArchivi(Archivi archivi) {
		this.archivi = archivi;
	}
	
	//nuovi aggiunti
	public static void effetuaLogin(ArchivioReteSemplice archivioReteBase, ArchivioRetePN archivioPN, Login1 login) {
		MyMenu menuLogin = new MyMenu(LOGIN,VOCI_INIZIALE);
		int scelta =0;
		do {
			scelta=menuLogin.scegli();
			switch(scelta) {
			case 1:
				loginConfiguratore(archivioReteBase, archivioPN, login);
				break;
			case 2:
				loginFruitore(archivioReteBase, archivioPN, login);
				break;
		     }
		 }while(scelta !=0);
	}
	
	// nuovi
	public static String inserUser() {
		Visualisazione.messagioInfo(USERNAME);
		//System.out.println(USERNAME);
		String username = inserisciDati();
		return username;
	}
	
	public static String inserPass() {
		Visualisazione.messagioInfo(PASSWORD);
		//System.out.println(PASSWORD);
		String password=inserisciDati();
		return password;
	}
	
	//nuovi agguinti
	public static void loginConfiguratore(ArchivioReteSemplice archivioReteBase, ArchivioRetePN archivioPN,Login1 login) {
		String user =inserUser();
		String pass=inserPass();
		if(login.verificaConfiguratore(user, pass)==true) {
			// too do
			ControllerConfiguratore.funzionalitaConfiguratore(archivioReteBase, archivioPN);
			
		}
		else {
			System.out.println(CREDENZIALE_ERRATE);
		}
		
	}
	
	public static void loginFruitore(ArchivioReteSemplice archivioReteBase, ArchivioRetePN archivioPN, Login1 login) {
		String user =inserUser();
		String pass=inserPass();
		if(login.verificaFruitore(user , pass)==true) {
			// too do
			ControllerFruitore.funzionalitaFruitore(archivioReteBase, archivioPN);
		}
		else {
			System.out.println(CREDENZIALE_ERRATE);
		}
		
	}

/*	public static void esegueFunzionalita(ArchivioReteSemplice archivioReteBase, ArchivioRetePN archivioPN) {
		MyMenu menuPrincipale = new MyMenu(RETI,VOCI_PRINCIPALE);
		int scelta=0;
		//Coppie relazioniPN=null;
		ReteSemplice reteBase =new ReteSemplice();
		//RetePN rete= new RetePN(relazioniPN/*,reteBase*//*);
		do {
			scelta=menuPrincipale.scegli();
			switch(scelta) {
			case 1:
				creaReteBase(archivioReteBase);
				break;
			case 2:
				creaRetePN(archivioPN);
				break;
			case 3:
				RetePN rete=ServizioRetePN.caricaRetePNCSV();
				 avviaSimulazuine(rete /*,relazioniPN*//*);
				break;
			case 4:
				 creaRetePNP();
				 break;
			case 5:
				RetePNP retePNP=ServizioRetePNP.caricaRetePNPCSV();
				 avviaSimuPNP( retePNP);
				break;
			case 6:
				 visualizzaRete();
				break;
				
			}	
		}while(scelta!=0);
	}*/
	
	// nuovi agguinti
	/*public static void funzionalitaConfiguratore(ArchivioReteSemplice archivioReteBase, ArchivioRetePN archivioPN) {
		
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
	*/
	//nuovi agguinti
	/*public static void funzionalitaFruitore(ArchivioReteSemplice archivioReteBase, ArchivioRetePN archivioPN) {
		
		MyMenu menuFruitore = new MyMenu(RETI,VOCI_FRUITORE);
		int scelta=0;
		ReteSemplice reteBase =new ReteSemplice();
		do {
			scelta=menuFruitore.scegli();
			switch(scelta) {
			case 1:
				RetePN rete=ServizioRetePN.caricaRetePNCSV();
				 avviaSimulazuine(rete /*,relazioniPN*//*;
				break;
			case 2:
				RetePNP retePNP=ServizioRetePNP.caricaRetePNPCSV();
				 avviaSimuPNP( retePNP);
				break;
			case 3:
				 visualizzaRete();
				break;
				
			}	
		}while(scelta!=0);
		
	}
	*/
	/*public static void creaReteBase(ArchivioReteSemplice archivioReteBase) {
		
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
	*/
	/*public static void visualizzaRete() {
		MyMenu menu = new MyMenu (RETI_SALVATE, VOCI_RETE_SALVATE);
		ReteSemplice rete= new ReteSemplice();
		CoppiePetri coppiePN = null;
		RetePN retePN= new RetePN(coppiePN);
		CoppiePetriPriorita coppiePNP =null;
		RetePNP retePNP = new RetePNP(coppiePNP);
		int scelta = 0;
		do {
			scelta=menu.scegli();
			switch(scelta) {
			case 1:
				ServizioRetteBase.caricaRete(rete);
				break;
				
			case 2:
				 ServizioRetePN.caricaRetePNCSV();
				break;
				
			case 3 :
				ServizioRetePNP.caricaRetePNPCSV();
				break;
			
			}
		}while (scelta!=0);
		
	}
	
	*/
/*	public static void creaRetePN(ArchivioRetePN archivioPN) {
		MyMenu menu= new MyMenu(RETI_PN , VOCI_PN);
	    ReteSemplice reteBase =new ReteSemplice();
	    CoppiePetri relazioniPN=null;
	   // Coppie relazioniPNP=null;
		int peso = VALORE_PESO_DEFAULT;
		//int priorita = 1;
	    RetePN rete= new RetePN(relazioniPN/*,reteBase*//*);
	  //  RetePNP retePNP =new RetePNP(relazioniPNP/*,rete*//*);
	    
	    reteBase=ServizioRetteBase.caricaRete(reteBase);
		int scelta = 0;
		do {
			 scelta=menu.scegli();
		     switch(scelta) {
		     /* case 1:
		    	 reteBase=caricaRete(reteBase);
		    	
		    	  break;*/
		     /* case 1:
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
	*/
	/*public static void creaRetePNP() {
		MyMenu menu = new MyMenu(RETI_PNP ,VOCI_PNP);
		 CoppiePetriPriorita relazioniPNP=null;
		 CoppiePetri relazioniPN=null;
		  RetePN retePN=new RetePN(relazioniPN);
		  // RetePN retePN =caricaRetePNCSV();
		   RetePNP retePNP =new RetePNP(relazioniPNP/*,rete*//*);
		   retePN =ServizioRetePN.caricaRetePNCSV();
		  int scelta =0;
		  do {
			  scelta=menu.scegli();
			  switch(scelta) {
			   /* case 1: 
			    	 retePN =ServizioRetePN.caricaRetePNCSV();
				  break;*/
			   /* case 1: 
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
	*/
	public static String inserisciDati() {
		String cred = InputDati.leggiStringa(DATI);
		return cred;
	}
	
	/*public static Transizione creaTransizione() {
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
			Visualisazione.visualizzaPosto(p);
			return p;
		}
		if(creaNodoId(id).ËUnaTransizione()==true) {
		   Transizione t= new Transizione(id);
		   System.out.println(t.getIdT());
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
				 System.out.println(marcatura);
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
			  System.out.println(cPN.prendiPosto().getMarcatura());
		 }
	  }
		System.out.println("la lista delle coppie pn");
		Visualisazione.visualizzaCoppiePN(coppie);
		return coppie ;
		
	}
	
	*/

	 /*  public static void  avviaSimulazuine(RetePN rete /*, Coppie relazioniPN*//*) {
		   OperazioneSuCoppiePN op= new OperazioneSuCoppiePN(rete);
		  
		    do{
			  // Nodi listTransiAbil=rete.getRelazioniPN().esisteTransAbil();
		    	List<CoppiaPetri> listTransiAbil=op.esisteTransAbil();
		    	//rete.getRelazioniPN().esisteTransAbil();
			   // Visualisazione.visualizzaCoppiePNList(listTransiAbil);
			   //int dim=listTransiAbil.getNodi().size();
		    	int dim=-1;
		    	if(listTransiAbil==null) {
		    		dim=0;
		    	}
		    	else{
		    	 	dim=listTransiAbil.size();
		    	}
			  System.out.println("dim vale"+dim);
			   
			   if(dim>1) {
				 System.out.println("LISTA TRANSIZIONE ABILITATE");
				 Visualisazione.visualizzaCoppiePNList(listTransiAbil);
				 System.out.println("scegli una transizione da fare scatate");
				 Transizione ti= creaTransizione();
				  for(int i= 0; i<dim;i++) {
					  CoppiaPetri c =listTransiAbil.get(i);
					   if((c.prendiTransizione().nodiUguali(ti))) {
						   op.scataTransizione(ti);
						  // rete.getRelazioniPN().scataTransizione(ti);
						   Visualisazione.visualizzaCoppiePN(rete.getRelazioniPN());
					   }
				   }
			   }
			   
			   if(dim==1) {
				   System.out.println("UNICA TRANSIZIONE ABILITATA:");
				   Visualisazione.visualizzaCoppiePNList(listTransiAbil);
				   for(int i=0;i<dim;i++) {
					   CoppiaPetri c= listTransiAbil.get(i);
					   Transizione t=c.prendiTransizione();
					   op.scataTransizione(t);
					  // rete.getRelazioniPN().scataTransizione(t);
					   Visualisazione.visualizzaCoppiePN(rete.getRelazioniPN());
				   }
			   }
				if(dim==0) {
					  System.out.println("NESSUNA TRANSIZIONE ABILITATA");
					   System.out.println("blocco critico!!");
					   return;
				   }
		   } while(InputDati.yesOrNo(PROSSEGUIRE));
	   }
	   */
	   
	 /*  public static CoppiePetriPriorita associaPriorita(RetePN rete , int priorita) {
		   CoppiePetriPriorita coppiePNP= new CoppiePetriPriorita();
		   for(int i=0;i<rete.getRelazioniPN().getListCoppie().size();i++) {
			   CoppiaPetri ci =rete.getRelazioniPN().getListCoppie().get(i);
			   priorita = InputDati.leggiInteroPositivo(MESS_PRIORITA);
			   CoppiaPetriPriorita coppiaPNP=new CoppiaPetriPriorita(ci.getPartenza(),ci.getArrivo(),ci.getPeso(),priorita);
			   System.out.println(priorita);
			   Visualisazione.visualizzaCoppiaPNP(coppiaPNP);
			   //coppiePNP.addCoppiaPN(coppiaPNP);
			   coppiePNP.getListCoppie().add(coppiaPNP);
		   }
		   Visualisazione.visualizzaCoppiePNPList(coppiePNP.getListCoppie());
		   System.out.println("numero di coppie"+ coppiePNP.getListCoppie().size());
		   return coppiePNP; 
	   }
	   
	   */
	  /* public static void avviaSimuPNP(RetePNP rete) {
		   
		   OperazioneSuCoppiePNP opP=new OperazioneSuCoppiePNP(rete);
		  // OperazioneSuCoppiePN op =new OperazioneSuCoppiePN();
		   
		   do {
			   System.out.println("inizio simulazione pnp");
			  //07.23 Visualisazione.visualizzaCoppiePNPList(rete.getCoppie().getListCoppie());
			   List<CoppiaPetriPriorita>relazioni =opP.CoppiePrioritaAlta();
			  // Visualisazione.visualizzaCoppiePNPList(relazioni);
			   //rete.getCoppie().coppiePrioritaAlta();
			  // System.out.println("OK");
			   int dim = relazioni.size();
			   System.out.println("dim vale"+dim);
			   
			   if(dim>1) {
				 Visualisazione.visualizzaCoppiePNPList(relazioni);
				 System.out.println("scegli una transizione da fare scatate");
				 Transizione ti= creaTransizione();
				  for(int i= 0; i<dim;i++) {
					  CoppiaPetriPriorita c =relazioni.get(i);
					   if((c.prendiTransizione().nodiUguali(ti))) {
						  opP.scataTransizione(ti);
						  // rete.getCoppie().scataTransizione(ti);
						   Visualisazione.visualizzaCoppiePNPList(rete.getCoppie().getListCoppie());
					   }
				   }
			   }
			   
			   if(dim==1) {
				   Visualisazione.visualizzaCoppiePNPList(relazioni);
				   for(int i=0;i<dim;i++) {
					   CoppiaPetriPriorita c=relazioni.get(i);
					   Transizione t=c.prendiTransizione();
					   opP.scataTransizione(t);
					   //rete.getCoppie().scataTransizione(t);
					   Visualisazione.visualizzaCoppiePNPList(rete.getCoppie().getListCoppie());
				   }
			   }
				if(dim==0) {
					   System.out.println("blocco critico!!");
					   return;
				   }
			   
		   }while(InputDati.yesOrNo(PROSSEGUIRE));
		   
	   }
		*/
		
}





