package rlc;
import java.util.Scanner;

public class CircuitoRLC2 {
	public static void main(String[] args) {
		
		//Inserindo valores:
		System.out.println("O programa vai calcular o valor da Corrente");
		Scanner scan = new Scanner(System.in);
		System.out.println("Insira a Parte Real da Impedância Re(Z): ");
		String rze = scan.nextLine();
		System.out.println("Insira a Parte Imaginária da Impendância Im(Z): ");
		String imz = scan.nextLine();
		System.out.println("Insira o Valor da Voltagem: ");
		String v = scan.nextLine();
		System.out.println("Insira o ângulo de fase da Voltagem(em graus): ");
		String tO = scan.nextLine();
		
		//Convertendo:
		Float R = Float.valueOf(rze).floatValue();
		Float Im = Float.valueOf(imz).floatValue();
		Float V = Float.valueOf(v).floatValue();
		Float O = Float.valueOf(tO).floatValue();
		
		//Encontrando o Valor da Corrente:
		float D = (float) Math.sqrt(Math.pow(R,2)+Math.pow(Im,2));
		float I = (float) (V/D);
		
		//Encontrando o Valor do Angulo
		double OVrad = O;
		double OZrad = (Math.atan(Im/R))*(180/Math.PI);
		double OIrad = ( OVrad - OZrad );
		
		//Apresentando os valores
		System.out.println("Valor de I: " + I);
		System.out.println("Valor do Angulo de I: " + OIrad);
	}
}
