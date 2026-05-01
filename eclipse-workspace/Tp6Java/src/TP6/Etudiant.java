package TP6;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.Collections;

public class Etudiant {

    private int id;
    private String nom;
    private double moyenne;

    public Etudiant(int id, String nom, double moyenne) {
        this.id = id;
        this.nom = nom;
        this.moyenne = moyenne;
    }

    public String toString() {
        return id + " - " + nom + " - " + moyenne;
    }

    public static void main(String[] args) {

        List<Etudiant> list = new ArrayList<>();

        list.add(new Etudiant(1, "mina", 17));
        list.add(new Etudiant(2, "maryam", 18));
        list.add(new Etudiant(3, "hamid", 19));
        list.add(new Etudiant(4, "jamal", 14));
        list.add(new Etudiant(5, "malak", 13));

        // afficher
        for (Etudiant e : list) {
            System.out.println(e);
        }

        // recherche
        for (Etudiant e : list) {
            if (e.nom.equals("mina")) {
                System.out.println("trouve: " + e.nom);
            }
        }

        // supprimer
        list.removeIf(e -> e.id == 3);

        // trier
        list.sort(Comparator.comparingDouble(e -> e.moyenne));

        // meilleur étudiant
        Etudiant best = Collections.max(list, Comparator.comparingDouble(e -> e.moyenne));
        System.out.println("Meilleur: " + best);
    }
}