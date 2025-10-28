package testearray;

import java.util.Arrays;

public class Arraysort2 {
	public static void main(String[] args) {
		String idx[] = {"A", "E", "C", "B", "D"};

		 

		
			System.out.println("Valores de um Array para ORDENAR/CLASSIFICAR: ");
			for(String valor : idx) {
				System.out.println(valor + "\t");
			}	
			System.out.println(" ");
			System.out.println(" ");
		
			
			Arrays.sort(idx);		
			System.out.println("Valores de um Array para ORDENADO/CLASSIFICADO: ");
			for(String valor : idx) {
				System.out.println(valor + "\t");
			}				
			System.out.println(" ");
			System.out.println(" ");

		
		
		
		
		
		
	}
	
}
