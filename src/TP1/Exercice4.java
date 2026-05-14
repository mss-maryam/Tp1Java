package TP1;
import java.util.Scanner;

public class Exercice4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Saisir N :");
		int n = sc.nextInt();
		int i = 1;
		int somme = 0;
		while(i <= n) {
			somme = somme + i;
			i++;
		}
		System.out.println("La somme est :" + somme);
5
	}

}
