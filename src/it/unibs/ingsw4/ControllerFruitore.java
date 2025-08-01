package it.unibs.ingsw4;

import java.util.List;

import RetiDB1.ServizioRetePN;
import RetiDB1.ServizioRetePNP;
import RetiDB1.ServizioRetteBase;
import RetiView.Visualisazione;
import it.unibs.fp.mylib.InputDati;
import it.unibs.fp.mylib.MyMenu;

public class ControllerFruitore {

	private final static String PREFFISSO_TRANSIZIONE="T";
	private final static String ID_TRANSIZIONE="INSERISCI UN NUMERO ASSOCIATO ALLA TRANSIZIONE";
	private final static String PROSSEGUIRE="VOUI PROSSEGUIRE";
	private final static String RETI ="LE DIVERSE TIPI DI RETE";
	private final static String RETI_SALVATE="VILIZUALIZZAZIONE RETE SALAVATE";
	
	private final static String []VOCI_FRUITORE = new String[] {
			"AVVIA SIMULAZIONE RETE DI PETRI",
			"AVVIA SIMULAZZIONE RETE DI PETRI CON PRIORITA",
			"VISUALIZZA DIVERSE RETE SALVATE"
		};
	private final static String[]VOCI_RETE_SALVATE=new String[] {
			"visualizza rete base",
			"visualizza rete di petri",
			"visualizza rete di petri con priorita"
	};
	
public static void funzionalitaFruitore(ArchivioReteSemplice archivioReteBase, ArchivioRetePN archivioPN) {
		
		MyMenu menuFruitore = new MyMenu(RETI,VOCI_FRUITORE);
		int scelta=0;
		ReteSemplice reteBase =new ReteSemplice();
		do {
			scelta=menuFruitore.scegli();
			switch(scelta) {
			case 1:
				RetePN rete=ServizioRetePN.caricaRetePNCSV();
				 avviaSimulazuine(rete /*,relazioniPN*/);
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
public static void  avviaSimulazuine(RetePN rete /*, Coppie relazioniPN*/) {
	 System.out.println("****  INIZIO SIMULAZIONE *** \n");
	  OperazioneSuCoppiePN op= new OperazioneSuCoppiePN(rete);
	 //  Visualisazione.visualizzaCoppiePN(rete.getRelazioniPN());
	  
	    do{
	    	// OperazioneSuCoppiePN op= new OperazioneSuCoppiePN(rete);
	    	//System.out.println("RETE DI PETRI SIMULATA");
	    	//Visualisazione.visualizzaCoppiePN(rete.getRelazioniPN());
	    	//System.out.println("COPPIE CON TRANSI ABILIATE");
	    	//Visualisazione.visualizzaCoppiePNList(op.transizioniAbilitate());

		  // Nodi listTransiAbil=rete.getRelazioniPN().esisteTransAbil();
	    	List<CoppiaPetri> listTransiAbil=op.transizioniAbilitate();//esisteTransAbil();
	    	//rete.getRelazioniPN().esisteTransAbil();
		    //Visualisazione.visualizzaCoppiePNList(listTransiAbil);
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
			 System.out.println("\n LISTA TRANSIZIONE ABILITATE \n");
			 Visualisazione.visualizzaCoppiePNList(listTransiAbil);
			 System.out.println(" \n scegli una transizione da fare scatate \n");
			 Transizione ti= creaTransizione();
			  for(int i= 0; i<dim;i++) {
				  CoppiaPetri c =listTransiAbil.get(i);
				   if((c.prendiTransizione().nodiUguali(ti))) {
					   op.scataTransizione(ti);
					  // rete.getRelazioniPN().scataTransizione(ti);
					   System.out.println("\n RETE AGGIORNATA: \n");
					   Visualisazione.visualizzaCoppiePN(rete.getRelazioniPN());
				   }
			   }
		   }
		   
		   if(dim==1) {
			   System.out.println("\n UNICA TRANSIZIONE ABILITATA: \n");
			   Visualisazione.visualizzaCoppiePNList(listTransiAbil);
			   for(int i=0;i<dim;i++) {
				   CoppiaPetri c= listTransiAbil.get(i);
				   Transizione t=c.prendiTransizione();
				   op.scataTransizione(t);
				  // rete.getRelazioniPN().scataTransizione(t);
				   System.out.println("\n RETE AGGIORNATA: \n");
				   Visualisazione.visualizzaCoppiePN(rete.getRelazioniPN());
			   }
		   }
			if(dim==0) {
				  System.out.println("\n NESSUNA TRANSIZIONE ABILITATA \n");
				   System.out.println("blocco critico!!");
				   return;
			   }
	   } while(InputDati.yesOrNo(PROSSEGUIRE));
}

public static void avviaSimuPNP(RetePNP rete) {
	  System.out.println("****  INIZIO SIMULAZIONE *** \n");
	   OperazioneSuCoppiePNP opP=new OperazioneSuCoppiePNP(rete);
	   //System.out.println("****  INIZIO SIMULAZIONE *** \n");
	  // OperazioneSuCoppiePN op =new OperazioneSuCoppiePN();
	   
	   do {
		  //07.23 Visualisazione.visualizzaCoppiePNPList(rete.getCoppie().getListCoppie());
		   List<CoppiaPetriPriorita>relazioni =opP.CoppiePrioritaAlta();
		  // Visualisazione.visualizzaCoppiePNPList(relazioni);
		   //rete.getCoppie().coppiePrioritaAlta();
		  // System.out.println("OK");
		   int dim=-1;
	    	if(relazioni==null) {
	    		dim=0;
	    	}
	    	else{
	    	 	dim=relazioni.size();
	    	}
		  //8 int dim =relazioni.size();
		   System.out.println("dim vale"+dim);
		   
		   if(dim>1) {
			   System.out.println("\n LISTA TRANSIZIONE ABILITA:\n");
			 Visualisazione.visualizzaCoppiePNPList(relazioni);
			 System.out.println("\n scegli una transizione da fare scatate\n");
			 Transizione ti= creaTransizione();
			  for(int i= 0; i<dim;i++) {
				  CoppiaPetriPriorita c =relazioni.get(i);
				   if((c.prendiTransizione().nodiUguali(ti))) {
					  opP.scataTransizione(ti);
					  // rete.getCoppie().scataTransizione(ti);
					  System.out.println("\n RETE AGGIORNATA: \n");
					   Visualisazione.visualizzaCoppiePNPList(rete.getCoppie().getListCoppie());
				   }
			   }
		   }
		   
		   if(dim==1) {
			   System.out.println("\n UNICA TRANSIZIONE ABILITATA:\n");
			   Visualisazione.visualizzaCoppiePNPList(relazioni);
			   for(int i=0;i<dim;i++) {
				   CoppiaPetriPriorita c=relazioni.get(i);
				   Transizione t=c.prendiTransizione();
				   opP.scataTransizione(t);
				   //rete.getCoppie().scataTransizione(t);
				   System.out.println("\n RETE AGGIORNATA: \n");
				   Visualisazione.visualizzaCoppiePNPList(rete.getCoppie().getListCoppie());
			   }
		   }
			if(dim==0) {
				 System.out.println("\n NESSUNA TRANSIZIONE ABILITATA \n");
				   System.out.println("blocco critico!!");
				   return;
			   }
		   
	   }while(InputDati.yesOrNo(PROSSEGUIRE));
	   
}

public static void visualizzaRete() {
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

public static Transizione creaTransizione() {
String idT=PREFFISSO_TRANSIZIONE + InputDati.leggiInteroPositivo(ID_TRANSIZIONE);
Transizione t = new Transizione(idT);
return t ;
}
	

}
