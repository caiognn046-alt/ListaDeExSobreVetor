package pctExercicio03;

import java.util.Scanner;

public class Exercicio03 {

	public static void main(String[] args) {
Scanner ler = new Scanner(System.in);
int maior =0;
		int lero[] = new int[6];
		System.out.println("digite 6 numeros");		
		for (int i = 0; i < lero.length; i++) {
			lero[i]=ler.nextInt();			
	
		}
		for (int i = 0; i < lero.length; i++) {
     
      if (lero[i]> maior) {
    	  maior = lero[i];
      }System.out.println(maior);
			
		}
	

		

		ler.close();

	}

}
