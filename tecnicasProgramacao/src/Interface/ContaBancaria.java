package Interface;

public abstract class ContaBancaria {
	protected int numConta;
	protected double saldo;
	
	public ContaBancaria() {
		
	}

	public int getNumConta() {
		return numConta;
	}

	public void setNumConta(int numConta) {
		this.numConta = numConta;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	public abstract void sacar(double valor);
	public abstract void depositar(double valor);
}
