package pctExercicio05Vetor;

import java.util.Scanner;

public class Exercicio05Vetor {

	public static void main(String[] args) {
Scanner ler = new Scanner(System.in);
	
		int lero[] = new int[5];
		System.out.println("digite 5 numeros");		
		for (int i = 0; i < lero.length; i++) {
			lero[i]=ler.nextInt();			
	
		}
		for (int i =  lero.length-1;i>=0; i--) {

			System.out.println(lero[i]);
	
		}
		
		
		

		ler.close();

	}

}
