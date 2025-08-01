package RetiDB1;

import java.io.File;


import RetiView.Visualisazione;
import it.unibs.fp.mylib.*;
import it.unibs.ingsw4.*;


public class ServizioRetteBase {
	
	private final static String FILE="inserire il numero assocciato al file";
	private  final static String MSG_NO_CAST = "ATTENZIONE PROBLEMI CON IL CAST";
	private  final static String MSG_OK_FILE = "CARICAMENTO DA FILE EFFETTUATO";
	private  final static String MSG_NO_FILE = "NON POSSO CARICARE DA FILE: ESEGUO CREAZIONE DA ZERO";
	
public static void salvataggio(ReteSemplice reteSemplice,ArchivioReteSemplice archivioRete) {
		
		String nomeFile ="ArchivioN"+InputDati.leggiInteroPositivo(FILE)+".txt";
		System.out.println(nomeFile);
		File fReteB=new File(nomeFile);
		if(!reteSemplice.reteCoretta()){
			System.out.println("rete non sinteticamente coretta");	
			return;
		}
		if((archivioRete.esisteReteBase(reteSemplice))==true) {
			//System.out.println("rete gia presente");
			return;	
		}
		if(fReteB.exists()) {
			System.out.println("file presente");
			return;
		}
			
		 if( ServizioFile.salvaSingoloOggettoCorect(fReteB, reteSemplice)) {
		    System.out.println("rete salvata");
		    archivioRete.addReteBase(reteSemplice);
            Visualisazione.visualizzaArchivio(archivioRete);
            return;
		  }
		 System.out.println("rete non salvata");
		 
	}

public static ReteSemplice caricaRete(ReteSemplice rete) {
	String nomeFile="ArchivioN"+InputDati.leggiInteroPositivo(FILE)+".txt";
	File fRete=new File(nomeFile);
	  boolean caricamentoRiuscito = false;
	  
		
	  if ( fRete.exists() )
		{
		 try 
		  {
			rete = (ReteSemplice)ServizioFile.caricaSingoloOggetto(fRete);
			Transizioni  transizioni = rete.getTransizioni();
			Posti  posti = rete.getPosti();
			CoppieBase relazioniFlusso=rete.getRelazioniDiFlusso();
		   }
		  catch (ClassCastException e)
		   {
			 System.out.println(MSG_NO_CAST);
			}
		   finally
			{
		      if ( (rete.getTransizioni() != null) && (rete.getPosti() != null)&&(rete.getRelazioniDiFlusso()!=null) )
			    {
				 System.out.println(MSG_OK_FILE);
				 caricamentoRiuscito = true;
				 Visualisazione.visualisazzioneReteS(rete);
				
				 return rete;
				 }
			  }
			
		 }
			
		 if (!caricamentoRiuscito)
		   {
			System.out.println(MSG_NO_FILE);
		   }
		 return null;

}

	

}
