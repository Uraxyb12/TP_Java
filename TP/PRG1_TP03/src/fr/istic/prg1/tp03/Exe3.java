package fr.istic.prg1.tp03;

import java.util.Scanner;

public class Exe3 {
	// Somme de 1 à n

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		int n = scan.nextInt();
		int somme = 0;

		for(int i = 1; i <= n-1; i++){
			somme += n;
			System.out.print(i+" + ");
		}
		System.out.print(n);
		somme += n;
		System.out.print(" = "+somme);

		scan.close();
	}

}
