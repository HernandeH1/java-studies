import java.util.ArrayList;

public class Empresa {
	private ArrayList<Funcionario> funcionario;
	
	public Empresa() {
		this.funcionario = new ArrayList<>();
	}
	
	//Um método adicionarFuncionario(Funcionario funcionario) para cadastrar funcionários.
	public void adicionarFuncionario(Funcionario funcionario) throws SalarioInvalidoException {
		if(funcionario.getSalarioBase() <= 0) {
			throw new SalarioInvalidoException("Salario Invalido!!!!!");
		}

	}
	//Um método listarFuncionarios() para exibir todos os funcionários.
	public void listarFuncionarios() 
	{
		if(funcionario.isEmpty())
		{
			System.out.println("Nenhum funcionario foi encontrado");
			return;
		}
		for(Funcionario f: funcionario) {
			f.exibirDados();
		}
	}
	//Um método calcularTotalBonificacoes() para somar as bonificações de todos os funcionários.
	public double calcularTotalBonificacoes() {
		double total = 0.0;
		for(Funcionario f: funcionario) 
		{
			if(f instanceof Bonificacao) 
			{
				total += ((Bonificacao) f).calcularBonificacao();
			}
		}
		return total;
	}
	//Atenção: utilize polimorfismo para trabalhar com os diferentes tipos de funcionários.

}
