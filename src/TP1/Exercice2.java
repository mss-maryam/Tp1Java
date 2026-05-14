package TP1;
import java.util.Scanner;

public class Exercice2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Nombre 1");
		int a = sc.nextInt();
		System.out.println("Nombre 2");
		int b = sc.nextInt();
		System.out.println("Nombre 3");
		int c = sc.nextInt();
		int max = a;
		if(b > max) {
			max = b;
		}
		if(c > max) {
			max = c;
		}
		System.out.println("le plus grand est :" + max);
		

	}

}
