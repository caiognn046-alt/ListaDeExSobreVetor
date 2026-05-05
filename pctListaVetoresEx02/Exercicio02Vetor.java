package pctListaVetoresEx02;

import java.util.Scanner;

public class Exercicio02Vetor {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
int lero[]= new int[5];
lero[0]=1;
lero[1]=2;
lero[2]=3;
lero[3]=4;
lero[4]=5;
for(int i=0; i<lero.length;i++) {
	System.out.println(lero[i]);
	
}
		
System.out.println(lero[0]+ lero[1]+lero[2]+lero[3]+lero[4]);	
		
		
		
		
		ler.close();
	}

}
