package it.unibs.fp.mylib;

import java.util.HashMap;
import java.util.Map;

public class Login1 {
	
    private final static String USER_CONFIGURATORE="admin";
    private final static String USER_FRUITORE="utente";
    private final static String PASS_CONFIGURATORE="sonoAdmin";
    private final static String PASS_FRUITORE="sonoUtente";
    
	private String username;
	private String pasword;
	private Map<String, String>credenziale;
	
	public Login1(String username , String pasword) {
		this.username = username;
		this.pasword= pasword;
		//this.credenziale= new HashMap<>();
	}
	public Login1() {
		this.username = username;
		this.pasword= pasword;
	}
	
	
	public String getUsername() {
		return username;
	}


	public void setUsername(String username) {
		this.username = username;
	}


	public String getPasword() {
		return pasword;
	}


	public void setPasword(String pasword) {
		this.pasword = pasword;
	}


	public  boolean verificaConfiguratore(String us , String pw) {
		if(us.equals(USER_CONFIGURATORE)&& pw.equals(PASS_CONFIGURATORE)) {
			return true;
		}
		return false;
	}
	
	public  boolean verificaFruitore(String us , String pw) {
		if(us.equals(USER_FRUITORE)&& pw.equals(PASS_FRUITORE)) {
			return true;
		}
		return false;
	}



}
