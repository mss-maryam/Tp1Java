package TP1;
import java.util.Scanner;
public class Exercice8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[][] mat = new int[3][3];
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				System.out.println("mat[" + i + "] = ");
				mat[i][j] = sc.nextInt();
			}
		}
		System.out.println("La matrice :");
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				System.out.println(mat[i][j] + " ");
			}
			System.out.println();
		}
		

	}

}
