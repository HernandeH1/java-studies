package Heranca;

public class Empregado extends Pessoa{
	private double salario;
	private String matricula;
	
	public Empregado() {
		
	}
	public Empregado(double salario, String matricula) {
		super();
		this.salario = salario;
		this.matricula = matricula;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}
	public String getMatricula() {
		return matricula;
	}
	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}
	
	public double valorInss() {
		return salario * 0.11;	
}
	
}
