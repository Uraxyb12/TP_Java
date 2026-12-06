package fr.istic.prg1.tp03;

public class Exe2 {
	// Conversion degrés Fahrenheit vers Celsius

	public static void main(String[] args) {

		for(double i = 250; i >= -20.0; i -= 10.0){
			System.out.println(i+" degrés F ---> "+((5.0/9.0)*i-160.0/9.0)+" degrés C");
		}

	}

}
