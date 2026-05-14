package TP1;
import java.util.Scanner;
public class Exercice10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[][] mat = new int[3][3];
		int[][]trans = new int[3][3];
		for (int i =0; i < 3; i++) {
			for(int j =0; j < 3; j++) {
				System.out.println("mat[" + i + "][" + j +"]");
				mat[i][j] = sc.nextInt();
			}
		}
		for(int i =0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				System.out.println(trans[i][j] + " ");
			}
			System.out.println();
		}
		
		

	}

}
