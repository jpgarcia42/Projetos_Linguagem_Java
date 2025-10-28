package testearray;

public class TesteArrayCopy {
	public static void main(String[] args) {
		
		char[] NOMECURSO = {'S','I','S','T','E','M','A'};
		char[] CODCURSO = new char[4];
		
		System.arraycopy(NOMECURSO, 0, CODCURSO, 0, 4);
		System.out.println(new String(CODCURSO));
			
		
	}
}
