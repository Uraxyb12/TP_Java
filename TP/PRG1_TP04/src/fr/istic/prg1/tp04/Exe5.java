package fr.istic.prg1.tp04;
import java.util.Scanner;

public class Exe5 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int h = scan.nextInt();
		int a = h;

		for(int i = 1; i <= h; i++){
			for(int j = 1; j<=a; j++){
				System.out.print("*");
			}
			System.out.println();
			a--;
		}

		for(int i = 1; i <= h; i++){
			System.out.print("*");
		}
		System.out.println();
		for(int i = 1; i<=h-2;i++){
			System.out.print("*");
			for(int j = 1; j<=h-2;j++){
				System.out.print(" ");
			}
			System.out.println("*");
		}
		for(int i = 1; i <= h; i++){
			System.out.print("*");
		}

		System.out.println();

		for(int i = 1; i<=h;i++){
			System.out.print("*");
		}
		System.out.println();
		int tour = h-2;
		for(int i = 1; i<=h-2;i++){
			for(int j = 1; j<=tour; j++){
				System.out.print(" ");
			}
			System.out.println("*");
			tour--;
		}
		for(int i = 1; i <= h; i++){
			System.out.print("*");
		}

		System.out.println();
		tour = h-1;
		int point = 1;
		for(int i = 1; i <= h;i++){
			for(int j = 1; j <= tour; j++){
				System.out.print(" ");
			}
			for(int j = 1; j<=point; j++){
				System.out.print("*");
			}
			tour--;
			point += 2;
			System.out.println();
		}

		System.out.println();
		point = 0;
		for(int i = 1; i <= h; i++){
			System.out.print("*");
			for(int j = 1; j <= h-2; j++){
				if(j==point){
					System.out.print("*");
				}else{System.out.print(" ");}
			}
			point++;
			System.out.print("*");
			System.out.println();
		}

		scan.close();
	}
}
