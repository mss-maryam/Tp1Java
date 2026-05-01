package TP6;
import java.util.*;
public class Classement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     TreeMap<Integer,String>etudiants = new TreeMap<>();
      etudiants.put(101, "Ali");
      etudiants.put(101, "Hamid");
      etudiants.put(101, "Aicha");
      etudiants.put(101, "Mina");
      System.out.println(etudiants);
      System.out.println("Premier: " +etudiants.firstEntry());
      System.out.println("Dernier: " + etudiants.lastEntry());
      System.out.println("superieur a 100");
      for(Map.Entry<Integer, String>e : etudiants.entrySet()) {
    	  if(e.getKey()>100) {
    		  System.out.println(e);
    	  }
    	  
      }
	}

}
