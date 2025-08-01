package RetiDB1;

import java.io.*;
//BufferedReader;



/*import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;*/

import RetiView.Visualisazione;
import it.unibs.fp.mylib.*;
import it.unibs.ingsw4.*;

public class ServizioRetePN {
	
	private final static String FILE="inserire il numero assocciato al file";
	private  final static String MSG_NO_CAST = "ATTENZIONE PROBLEMI CON IL CAST";
	private  final static String MSG_OK_FILE = "CARICAMENTO DA FILE EFFETTUATO";
	private  final static String MSG_NO_FILE = "NON POSSO CARICARE DA FILE: ESEGUO CREAZIONE DA ZERO";
	
	public static void salvaCSV(RetePN rete, ArchivioRetePN archivioPN) {
		 String nomeFile="ArchivioPN"+InputDati.leggiIntero(FILE)+".csv";
		 System.out.println(nomeFile);
		
			if((archivioPN.esisteRetePN(rete))==true) {
				System.out.println("retePN gia presente");
				return;	
			}
			/*if(nomeFile.exists()) {
				System.out.println("file presente");
				return;
			}*/
			
			try (PrintWriter uscita = new PrintWriter(new BufferedWriter(new FileWriter(nomeFile)));){
				
				for(int i=0; i<rete.getRelazioniPN().getListCoppie().size();i++) {
					//mit printPN(rete);
					CoppiaPetri c = rete.getRelazioniPN().getListCoppie().get(i);
					uscita.println(c.getPartenza().getId()+","+c.getArrivo().getId()+","+c.getPeso()+","+c.prendiPosto().getMarcatura());
					
				}
				//uscita.println(rete.getRelazioniPN());
				 archivioPN.addRetePN(rete);
				System.out.println("rete pn salvata corettamente");
			}catch (Exception e) {
				 System.out.println("problemi con la scrittura su fila:" + nomeFile);
				// return false;
			}
		}
	
	
	public static void salvaSuCSV(RetePN rete, ArchivioRetePN archivioPN) {
		//System.out.println("CONTENUTO DELLA RETE PRIMA DI ESSERE SALVATA SU CSV");
		//Visualisazione.visualizzaCoppiePN(rete.getRelazioniPN());
		
		 String nomeFile="ArchivioPN"+InputDati.leggiIntero(FILE)+".csv";
		 System.out.println(nomeFile);
		 
		 if((archivioPN.esisteRetePN(rete))==true) {
				System.out.println("retePN gia presente");
				return;	
		 }
	try (BufferedWriter uscita = new BufferedWriter((new FileWriter(nomeFile)));){
				uscita.write("Nodo1,Nodo2,Peso,Marcatua");
				uscita.newLine();
				for(int i=0; i<rete.getRelazioniPN().getListCoppie().size();i++) {
					//mit printPN(rete);
					CoppiaPetri c = rete.getRelazioniPN().getListCoppie().get(i);
					uscita.write(c.getPartenza().getId()+","+c.getArrivo().getId()+","+c.getPeso()+","+c.prendiPosto().getMarcatura());
					uscita.newLine();
				}
				uscita.close();
				//uscita.println(rete.getRelazioniPN());
				 archivioPN.addRetePN(rete);
				System.out.println("rete pn salvata corettamente");
			}catch (Exception e) {
				 System.out.println("problemi con la scrittura su fila:" + nomeFile);
				// return false;
			}
		
	}
	
	public static RetePN caricaRetePNDaCSV() {
		String nomeFile="ArchivioPN"+InputDati.leggiInteroPositivo(FILE)+".csv";
		File fRete=new File(nomeFile);
		System.out.println(fRete);
	    boolean caricamentoRiuscito = false;
		CoppiePetri coppie =new CoppiePetri();
		RetePN rete= new RetePN(coppie);
	     try  {
	    	 BufferedReader in =new BufferedReader(new FileReader(fRete));
			  String line="";
			  while((line=in.readLine())!=null) {
				  String[] tokens= line.split(",");
				  String idP= tokens[0];
				  String idA= tokens[1];
				  //System.out.println("arrivo "+idA);
				  int p =Integer.parseInt(tokens[2]);
				  int m= Integer.parseInt(tokens[3]);
				  Nodo partenza=ControllerConfiguratore.prendiNodi(idP ,m);
				  Nodo arrivo=ControllerConfiguratore.prendiNodi(idA ,m);
				  CoppiaPetri coppia =new CoppiaPetri(partenza ,arrivo,p);  
				  coppie.getListCoppie().add(coppia);
			  }
			 // RetePN rete=new RetePN(coppie);
			 // Visualisazione.visualizzaCoppiePNList(coppie.getListCoppie());
			  Visualisazione.visualisazzioneRetePN(rete);
			  return rete; 
	     }
		  catch(Exception e) {
			  
		  }
				
			if (!caricamentoRiuscito)
			   {
				System.out.println(MSG_NO_FILE);
			   }
			 return null;

	}
	
	public static RetePN caricaRetePNCSV() {
		String nomeFile="ArchivioPN"+InputDati.leggiInteroPositivo(FILE)+".csv";
		File fRete=new File(nomeFile);
		System.out.println(fRete);
	    boolean caricamentoRiuscito = false;
		CoppiePetri coppie =new CoppiePetri();
		RetePN rete= new RetePN(coppie);
	     try  {
	    	 BufferedReader in =new BufferedReader(new FileReader(fRete));
	    	 String header= in.readLine();
			  String line;
			  while((line=in.readLine())!=null) {
				  String[] tokens= line.split(",");
				  String idP= tokens[0];
				  String idA= tokens[1];
				  //System.out.println("arrivo "+idA);
				  int p =Integer.parseInt(tokens[2]);
				  int m= Integer.parseInt(tokens[3]);
				  Nodo partenza=ControllerConfiguratore.prendiNodi(idP ,m);
				  Nodo arrivo=ControllerConfiguratore.prendiNodi(idA ,m);
				  CoppiaPetri coppia =new CoppiaPetri(partenza ,arrivo,p);  
				  coppie.getListCoppie().add(coppia);
			  }
			 // RetePN rete=new RetePN(coppie);
			 // Visualisazione.visualizzaCoppiePNList(coppie.getListCoppie());
			  Visualisazione.visualisazzioneRetePN(rete);
			  return rete; 
	     }
		  catch(Exception e) {
			  
		  }
				
			if (!caricamentoRiuscito)
			   {
				System.out.println(MSG_NO_FILE);
			   }
			 return null;

	}


}
