package TP1;
import java.util.Scanner;
public class Exercice12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("saisir une chaine");
		String ch = sc.nextLine();
		int compteur = 0;
		for(int i =0; i < ch.length(); i++ma) {
			char c = Character.toLowerCase(ch.charAt(i));
			if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'y') {
				compteur++;
			}
		}
		System.out.println("Nombre de voyelles : " + compteur);

	}

}
