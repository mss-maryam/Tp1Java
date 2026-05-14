package TP1;
import java.util.Scanner;
public class Exercice6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] tab = new int[10];
		for (int i =0; i < 10; i++) {
			System.out.println("tab[" + i +"] = ");
			tab[i] = sc.nextInt();
		}
		System.out.println("Nombr a rechercher : ");
		int x = sc.nextInt();
		boolean trouve = false;
		for(int i = 0; i < 10; i++) {
			if(tab[i] == x) {1
				System.out.println("Trouve a la position : " + i);
				trouve = true;
			}
		}
		if(!trouve) {
			System.out.println("Nombre non trouve");
		}

	}

}
