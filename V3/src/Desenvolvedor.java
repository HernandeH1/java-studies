
public class Desenvolvedor extends Funcionario implements Bonificacao {
	
	private int horasExtras;
	
	public Desenvolvedor(String nome, int matricula, double salarioBase, int horasExtras) {
		super(nome, matricula, salarioBase);
		this.horasExtras = horasExtras;
	}

	public int getHorasExtras() {
		return horasExtras;
	}

	public void setHorasExtras(int horasExtras) {
		this.horasExtras = horasExtras;
	}
	
	@Override
	public double calcularSalario() {
		return getSalarioBase() + horasExtras * 50.0; 
	}
	@Override
	public double calcularBonificacao() {
		return getSalarioBase() * 0.05;
	}
	
	
}
