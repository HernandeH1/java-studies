package Interface;

public class ContaPoupanca extends ContaBancaria{
	private double limite;
	public ContaPoupanca(){
		
	}
	@Override
	public void depositar(double valor) {
		saldo += valor;
	}
	@Override
	public void sacar(double valor) {
		if ((saldo + limite) >= valor) {
            saldo -= valor; // Permite saldo negativo respeitando o limite
        }
	}
	
}
