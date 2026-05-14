package TP1;
import java.util.Scanner;
public class Exercice5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Taille de tableau");
		int N = sc.nextInt();
		int[] tab = new int[N];
		for(int i = 0; i < N; i++) {
			System.out.println("tab[" + i +"] = ");
			tab[i] = sc.nextInt();
			
		}
		System.out.println("Les elements du tableau");
		for(int i = 0; i < N; i++) {
			System.out.println(tab[i]);
		}

	}

}
