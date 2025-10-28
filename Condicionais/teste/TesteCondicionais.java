package teste;

import java.util.Scanner;

public class TesteCondicionais {
		public static void main(String[] args) {
			double nota;
			Scanner s = new Scanner(System.in);
			nota = s.nextDouble();
			if (nota > 6.5) {
				System.out.println("Aprovado");	
			}
			else if (nota == 6.5) {
				System.out.println("Na Média");
			}
			else {
				System.out.println("Reprovado");
			}
		}
}
