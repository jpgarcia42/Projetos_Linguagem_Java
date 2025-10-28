package testearray;
import java.util.*;

public class Arraysort {
	public static void main(String[] args) {
		/*
		 * Teste de Comentário do Juan
		 *      *****    *****     *****    ***************    *****     *****    
		 *      *****    *****     *****    ***************    ******    *****
		 *      *****    *****     *****    ***************    ******    *****
		 *      *****    *****     *****    *****     *****    *******   *****
		 *      *****    *****     *****    *****     *****    *******   *****
		 *      *****    *****     *****    ***************    ***** *** *****
		 *      *****    *****     *****    ***************    *****  ** *****
		 ***    *****    *****     *****    ***************    *****   *******
		 ***    *****    *****     *****    *****     *****    *****   *******
		 ************    ***************    *****     *****    *****    ******
		 ************    ***************    *****     *****    *****    ******
		 ************    ***************    *****     *****    *****     *****      
		 * 
		 * */
		int idx[] = {2, 1, 9, 6, 4};
		
		System.out.println("Valores de um Array para ORDENAR/CLASSIFICAR: ");
		for(int valor : idx) {
			System.out.println(valor + "\t");
		}
		
		
		Arrays.sort(idx);
		
		System.out.println(" ");
		System.out.println(" ");
		
		
		
		
		System.out.println("Valores de um Array para ORDENADO/CLASSIFICADO: ");
		for(int valor : idx) {
			System.out.println(valor + "\t");
		}				
		System.out.println(" ");
		System.out.println(" ");
		
		
		
		
		
	}
}
