package TP6;
import java.util.*;

public class Notes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String,Double>notes = new HashMap<>();
		notes.put("Ali",14.5);
		notes.put("Sara",16.6);
		notes.put("Omar",12.0);
	
			System.out.println("Liste les notes:");
			for(Map.Entry<String,Double>e : notes.entrySet()) {
				System.out.println(e.getKey() + " : " + e.getValue());
			}
			String nom = "Sara";
			if(notes.containsKey(nom)) {
				System.out.println("Note de" + nom + " = " + notes.get(nom));
			}else {
				System.out.println("Etudiant non trouve");
			}
			notes.put("Ali",15.5 );
			System.out.println("Nouvelle note Ali:" + notes.get("Ali"));
			notes.remove("Omar");
			System.out.println("Apres suppression:");
			System.out.println(notes);
			double somme = 0;
			for(double note:notes.values()) {
				somme =+ note;
			}
			double moyenne = somme /notes.size();
			System.out.println("Mayenne generele:" + moyenne);
		}

	}


