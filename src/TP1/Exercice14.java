package TP1;
import java.util.Scanner;
public class Exercice14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Saisir une chaine :");
		String ch = sc.nextLine();
		String invervse = "";

	
	for(int i = ch.length() - 1; i >= 0; i--) {
		inverse = inverse + ch.charAt(i);
	}
	if(ch.equalsIgnoreCase(inverse)) {
		System.out.println("La chaine est un palindrome");
		
	}else {
		System.out.println("La chaine n'est pas un palindrome");
	}

}
}
