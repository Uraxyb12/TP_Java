package fr.istic.prg1.tp04;

public class Exe1 {

    public static void main(String[] args) {
        int ligne = 10;
        int colonne = 4;

        for(int i = 1; i<=colonne; i++){
            for(int j = 1; j<=ligne; j++){
                System.out.print(".");
            }
            System.out.println();
        }

    }
}
