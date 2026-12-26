
public class Gerente extends Funcionario implements Bonificacao {
	private double bonus;
	
	public Gerente(String nome, int matricula, double salarioBase, double bonus) {
		super(nome, matricula, salarioBase);
		this.bonus = bonus;
	}
	
	public double getBonus() {
		return bonus;
	}
	
	public void setBonus(double bonus) {
		this.bonus = bonus;
	}
	
	@Override
	public double calcularSalario() {
		return getSalarioBase() + bonus; 
	}
	@Override
	public double calcularBonificacao() {
		return getSalarioBase() * 0.10;
	}
	
}
