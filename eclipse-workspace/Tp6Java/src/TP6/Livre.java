package TP6;
import java.util.*;
public class Livre {

	String isbn;
	String titre;
	String auteur;
	int annee;
public Livre(String isbn,String titre,String auteur,int annee) {
	this.isbn=isbn;
	this.titre=titre;
	this.auteur=auteur;
	this.annee=annee;
}	
public String toString() {
	return titre + " - " + auteur + "(" + annee + ")";
}
public class Bibliotheque{
	public static void main(String[]args) {
		ArrayList<Livre>livres = new ArrayList<>();
		livres.add(new Livre("1","java","Ali",2020));
		livres.add(new Livre("2","Python","Sara",2021));
		HashSet<String> categories = new HashSet<>();
        categories.add("Informatique");
        categories.add("Science");

        // HashMap emprunts
        HashMap<String, Livre> emprunts = new HashMap<>();

        emprunts.put("Etudiant1", livres.get(0));

        // Rechercher livre
        for (Livre l : livres) {
            if (l.titre.equals("Java")) {
                System.out.println("Trouvé: " + l);
            }
        }

        // Supprimer livre
        livres.removeIf(l -> l.titre.equals("Python"));

        // Afficher livres
        System.out.println("Livres disponibles:");
        for (Livre l : livres) {
            System.out.println(l);
        }

        // Rapport final
        System.out.println("Nombre livres: " + livres.size());
        System.out.println("Catégories: " + categories);
        System.out.println("Emprunts: " + emprunts);
		
		
	}
}

	}


