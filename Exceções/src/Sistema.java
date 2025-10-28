
public class Sistema {
	public static void main(String[] args) {
		System.out.println("Rodando o Sistema");
		
		Aluno alunos = new Aluno();
		
		int indice = 1;
		
		if(indice >= 0 && indice <50) {
			System.out.println(alunos[indice]);
		}
		else {
			System.out.println("Aluno Inexistente");
		}
	}
}
