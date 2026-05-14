package TP1;
import java.util.Scanner;

public class Exercice1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Saisir un entier :" );
		int n = sc.nextInt();
		if(n > 0) {
			System.out.println("Positif");
		}else {if(n < 0) {
			System.out.println("Negatif");
		}else {
			System.out.println("Nul");
		}
			
		}
			
		
		
		

	}

}
