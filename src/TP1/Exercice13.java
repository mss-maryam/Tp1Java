package TP1;
import java.util.Scanner;
public class Exercice13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Saisir un chain : ");
		String ch = sc.nextLine();
		String inverse = "";
		for(int i = ch.length() - 1; i >=0; i--) {
			inverse = inverse + ch.charAt(i);
		}
		System.out.println("chaine inversee : " + inverse);
		}

	}


