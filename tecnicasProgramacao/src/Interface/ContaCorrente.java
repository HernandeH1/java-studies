package Interface;

public class ContaCorrente extends ContaBancaria {
	public ContaCorrente(){
		
	
	}
	private double taxaDeOperacao;
	
	@Override
	public void depositar(double valor) {
		saldo += valor - taxaDeOperacao;
	}
	@Override
	public void sacar(double valor) {
	        if (saldo >= (valor + taxaDeOperacao)) {
	            saldo -= (valor + taxaDeOperacao);
	        }
	}
	
}
