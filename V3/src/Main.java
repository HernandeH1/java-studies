
public class Main {
	public static void main(String[] args) {
		Empresa empresa = new Empresa();
		
		Funcionario grnt1 = new Gerente("Bolsonaro", 1, 6000, 1500.0);
		Funcionario grnt2 = new Gerente("Lula", 2, 0.0, 1000.0);
		Funcionario dev1 = new Desenvolvedor("Nikolas", 3, 4000.0, 10);
		Funcionario dev2 = new Desenvolvedor("Michelle", 4, 4500.0, 5);
		
		Funcionario[] candidatos = {grnt1, grnt2, dev1, dev2};
		for(Funcionario f: candidatos) {
			try {
				empresa.adicionarFuncionario(f);
			}catch(SalarioInvalidoException e) {
				System.out.println(e.getMessage());
			}
		}
		empresa.listarFuncionarios();
		empresa.calcularTotalBonificacoes();
	}
}
