package TP6;

import java.util.LinkedList;

public class client {
   public int numero;
   public String nom;
public client(int numero,String nom) {
	this.numero=numero;
	this.nom=nom;
	
} 
public String toString() {
	return numero + " -" + nom;
}
public class TestFile{
	public static void main(String[]args) {
		LinkedList<client>file = new LinkedList<>();
		file.add(new client(1,"Ali"));
		file.add(new client(2,"sara"));
		System.out.println(file);
		file.poll();
		file.addLast(new client(3,"khadija"));
		System.out.println("Premier:" + file.peek());
	}
}


}
