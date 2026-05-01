package TP6;


import java.util.HashSet;
import java.util.TreeSet;

public class Matieres {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<String>matieres = new HashSet<>();
		  matieres.add("Math");
		  matieres.add("Info");
		  matieres.add("Math");
		System.out.println(matieres);
		TreeSet<String>tri = new TreeSet<>(matieres);
		System.out.println(tri);
		  
		  		

	}

}
