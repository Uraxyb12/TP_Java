package fr.istic.prg1.tp04;

public class Exe3 {

    public static void main(String[] args) {
        int a = 2;
        int b = 3;
        int c = 2;
        int link = a;

        for(int i = 1; i<b; i++){
            a+=link;
        }

        link = a;

        for(int i = 1; i<c; i++){
            a+=link;
        }

        System.out.println(a);

    }
}
