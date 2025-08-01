package RetiView;
import java.util.*;

import it.unibs.ingsw4.*;


public class Visualisazione {
	private final static String MESSAGGIO_ERRORE="ATTENZIONE.. ELEMENTO NON VALIDO";
	private final static String MESSAGGIO_DOPPIONE="ATTENZIONE..ELEMENTO GIA PRESENTE";
	private final static String DESCRIZIONE_NODI="LISTA NODI DELLA RETE:";
	
	
	public static void messaggioErrore() {
		System.out.println(MESSAGGIO_ERRORE);
		
	}
	public static void messaggioDoppione() {
		System.out.println(MESSAGGIO_DOPPIONE);
	}
	
	public static void messagioInfo(String msg) {
		System.out.println(msg);
	}
	
	

	public static void visualisazzioneReteS(ReteSemplice rete) {
		//visualizzaLista(rete.getPosti());
		//visualizzaLista(rete.getTransizioni());
		visualizzaCoppie(rete.getRelazioniDiFlusso());
		
	}
	public static void visualisazzioneRetePN(RetePN rete) {
		//visualizzaLista(rete.getPosti());
		//visualizzaLista(rete.getTransizioni());
		visualizzaCoppiePN(rete.getRelazioniPN());
		
	}
	

  public static  void visualizzaLista(Nodi listaNodi) {
     String s = "";
	 for (int i = 0; i < listaNodi.getNodi().size(); i++) {
		Nodo nodo =  listaNodi.getNodi().get(i);
		s = s  + nodo.getId() + '\n';
	}
    System.out.println(s);
	
}
  
  public static void visualizzaCoppia(CoppiaBase c) {
	  System.out.println(c.getPartenza().getId()+"---->"+c.getArrivo().getId()); 
  }
  
   static void visualizzaCoppiaPN(CoppiaPetri c){
	  visualizzaCoppia(c);
	   //System.out.println(c.getPartenza().getId()+"---->"+c.getArrivo().getId()); 
	  System.out.println(" peso della relazione: "+c.getPeso());
	  System.out.println(" marcatura del posto: "+c.prendiPosto().getMarcatura());
	  
  }
  
  public static void visualizzaCoppiaPNP(CoppiaPetriPriorita c) {
	 // System.out.println("transizioni con priorita");
	  visualizzaCoppiaPN(c);
	  System.out.println("priorita della relazione : " + c.getPriorita());
  }

   public static void visualizzaCoppie(CoppieBase listaCoppie) {
	 for(Map.Entry<Nodo, Nodo> copp: listaCoppie.getRelazioni().entrySet()) {
		  CoppiaBase c= new CoppiaBase(copp.getKey(),copp.getValue());
		  //System.out.println(c.getPartenza().getId()+"---->"+c.getArrivo().getId());
		  visualizzaCoppia(c);	
	}
	 
 }
   
   public static void visualizzaCoppiePN(CoppiePetri coppiePN) {
	   if(coppiePN!=null) {
		
	   for(int i=0; i<coppiePN.getListCoppie().size();i++) {
		   CoppiaPetri c = coppiePN.getListCoppie().get(i);
		   visualizzaCoppiaPN(c);
	   }
	   }
	   else {
		   messagioInfo("LISTA VUOTA");
		  return; 
	   }
	   
		 
	}
   public static void visualizzaCoppiePNPList(List <CoppiaPetriPriorita>coppie) {
	   
	   if(coppie != null) {
		
	   for(int i=0; i<coppie.size();i++) {
		   CoppiaPetriPriorita c = coppie.get(i);
		   visualizzaCoppiaPNP(c);
	   }
	   }
	   else {
		   messagioInfo("LISTA VUOTA");
		   return;
	   }
		 
	}
   
   public static void visualizzaCoppiePNList(List <CoppiaPetri>coppiePN) {
	   if(coppiePN != null) {
	   for(int i=0; i<coppiePN.size();i++) {
		   CoppiaPetri c = coppiePN.get(i);
		   visualizzaCoppiaPN(c);
	   }
	   }
	   else {
		   messagioInfo("LISTA VUOTA");
		   return; 
	   }
		 
	}
   
   
   
   public static void visualizzaArchivio(ArchivioReteSemplice archivio) {
	   for(int i= 0; i<archivio.getListaReteBase().size(); i++) {
		   System.out.println("RETE BASE");
		   visualisazzioneReteS(archivio.getListaReteBase().get(i));
	   } 
   }
  /* public static void visualizzaRelazioniPN(RetePN rete) {
	   for(Map.Entry<Nodo, Nodo> copp: rete.getReteBase().getRelazioniDiFlusso().getRelazioni().entrySet()) {
			String  partenza = copp.getKey().getId();
			String  arrivo= copp.getValue().getId();
			int peso = rete.getPeso();
			int marcatura=rete.getMarcaturaIniziale();
			System.out.printf(partenza+ " ---> "+ arrivo);
			System.out.printf("peso della relazione:"+peso);
			System.out.println("marcatura iniziale del posto:"+marcatura);
			  
		}
	   
   }*/
public static void visualizzaListalist(List<Nodo> nodi) {
	  String s = "";
		 for (int i = 0; i < nodi.size(); i++) {
			Nodo nodo =  nodi.get(i);
			s = s  + nodo.getId() + '\n';
		}
	    System.out.println(s);
}

 public static void  visualizzaPosto(Posto p) {
	 System.out.println(p.getIdP());
	 System.out.println(p.getMarcatura());
 }
   

	
	
}

