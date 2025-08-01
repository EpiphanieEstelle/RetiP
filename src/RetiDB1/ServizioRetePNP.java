package RetiDB1;

import java.io.BufferedReader;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

import RetiView.Visualisazione;
import it.unibs.fp.mylib.*;
import it.unibs.ingsw4.*;

public class ServizioRetePNP {
	
	private final static String FILE="inserire il numero assocciato al file";
	private  final static String MSG_NO_CAST = "ATTENZIONE PROBLEMI CON IL CAST";
	private  final static String MSG_OK_FILE = "CARICAMENTO DA FILE EFFETTUATO";
	private  final static String MSG_NO_FILE = "NON POSSO CARICARE DA FILE: ESEGUO CREAZIONE DA ZERO";
	
	public static void salvaPNPCSV(RetePNP retePNP) {
		 String nomeFile="ArchivioPNP"+InputDati.leggiIntero(FILE)+".csv";
		 System.out.println(nomeFile);
			
			try (PrintWriter uscita = new PrintWriter(new BufferedWriter(new FileWriter(nomeFile)));){// questo pezzo di codice è quasi lo stesso di salva sucsv ma cè priorita qua
				for(int i=0; i<retePNP.getCoppie().getListCoppie().size();i++) {
					System.out.println("num delle cppie da stampare ="+retePNP.getCoppie().getListCoppie().size());
					CoppiaPetriPriorita c = retePNP.getCoppie().getListCoppie().get(i);
					Visualisazione.visualizzaCoppiaPNP(c);
					//uscita.println(c.getCoppiaPN().getPartenza()+","+c.getPriorita());
				   uscita.println(c.getPartenza().getId()+","+c.getArrivo().getId()+","+c.getPeso()+","+c.prendiPosto().getMarcatura()+","+c.getPriorita());
					// come posso fare per inglobare la priorita qua?? posso usare un if per differenziare i casi ?? retePN e retePNP unica differenza la priorota per ogni coppia
				    System.out.println("num delle cppie da stampare ="+retePNP.getCoppie().getListCoppie().size());
				}
				//uscita.println(rete.getRelazioniPN());
				System.out.println("rete pnp salvata corettamente");
			}catch (Exception e) {
				 System.out.println("problemi con la scrittura su fila:" + nomeFile);
				// return false;
				 
			}
		}
	
	public static RetePNP caricaRetePNPCSV() {
		String nomeFile="ArchivioPNP"+InputDati.leggiInteroPositivo(FILE)+".csv";
		File fRete=new File(nomeFile);
		System.out.println(fRete);
	    boolean caricamentoRiuscito = false;
		CoppiePetri coppie =new CoppiePetri();
		CoppiePetriPriorita coppiePNP=new CoppiePetriPriorita();
	     try  {
	    	 BufferedReader in =new BufferedReader(new FileReader(fRete));
			  String line;
			  while((line=in.readLine())!=null) {
				  String[] tokens= line.split(",");
				  String idP= tokens[0];
				  String idA= tokens[1];
				  System.out.println("arrivo "+idA);
				  int p =Integer.parseInt(tokens[2]);
				  int m= Integer.parseInt(tokens[3]);
				  int pr =Integer.parseInt(tokens[4]);
				  Nodo partenza=ControllerConfiguratore.prendiNodi(idP ,m);
				  Nodo arrivo=ControllerConfiguratore.prendiNodi(idA ,m);
				  CoppiaPetri coppia =new CoppiaPetri(partenza ,arrivo,p); 
				  
				  coppie.getListCoppie().add(coppia);
				  CoppiaPetriPriorita coppiaPNP=new CoppiaPetriPriorita(coppia.getPartenza(),coppia.getArrivo(),coppia.getPeso() , pr);
				 // Visualisazione.visualizzaCoppiaPNP(coppiaPNP);
				  coppiePNP.getListCoppie().add(coppiaPNP);
				 // coppie.getListCoppie().add(coppiaPNP);
				 // Visualisazione.visualizzaCoppiePNPList(coppie.getListCoppie());
			   }
			//  RetePN rete=new RetePN(coppie);
			  RetePNP retePNP= new RetePNP(coppiePNP);
			  Visualisazione.visualizzaCoppiePNPList(coppiePNP.getListCoppie());
			  return retePNP; 
			  
	     }
		  catch(Exception e) {
			  
		  }
				
			if (!caricamentoRiuscito)  {
				System.out.println(MSG_NO_FILE);
			   }
			 return null;
	}
}
