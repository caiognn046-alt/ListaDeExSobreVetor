package pctExercicio4;

import java.util.Scanner;

public class Exercicio04 {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		int quant = 0;
		
		int lero[] = new int[8];
		
		System.out.println("digite 8 numeros inteiros");
		for (int i = 0; i < lero.length; i++) {
			lero[i] = ler.nextInt();

		}
		for (int i = 0; i < lero.length; i++) {
			if (lero[i] % 2 == 0) {
				System.out.println("os numero pares colocados são" + " = " + lero[i]);
				quant++;
			}
			

		}
System.out.println("tem essa quantidade de numeros pares"+" = "+quant);
		ler.close();
	}

}
