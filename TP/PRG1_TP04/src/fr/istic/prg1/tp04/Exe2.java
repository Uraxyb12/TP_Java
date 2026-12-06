package fr.istic.prg1.tp04;

public class Exe2 {

    public static void main(String[] args) {
        System.out.print("x");
        for(int i = 1; i<=9; i++){
            System.out.print(" "+i);
        }
        System.out.println();
        int y = 1;
        int chiffre = 1;
        int tour = 1;

        for(int i = 1; i<=9; i++){
            System.out.print(y);
            System.out.print(" ");
            y++;
            for(int j = 1; j<=9; j++){
                System.out.print(chiffre*tour+" ");
                chiffre++;
            }
            System.out.println();
            chiffre = 1;
            tour++;
        }

    }
}