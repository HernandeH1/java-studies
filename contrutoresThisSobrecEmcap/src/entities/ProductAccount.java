package entities;

public class ProductAccount 
{
	private int number;
	private String holder;
	private double balance;
	
	public ProductAccount(int number, String holder) {
		super();
		this.number = number;
		this.holder = holder;
	}
	public ProductAccount(int number, String holder, double initialDeposit) {
		super();
		this.number = number;
		this.holder = holder;
		deposit(initialDeposit); 
		// encapsulando um modelo de negócio.(regra de negócio)..
	}

	public int getNumber() {
		return number;
	}
	// Como o number não muda, não precisa do setNumber()
	// {}
	public String getHolder() {
		return holder;
	}

	public void setHolder(String holder) {
		this.holder = holder;
	}

	public double getBalance() {
		return balance;
	}
	// Como o number não muda, não precisa do setNumber()
	// {}
	
	public void deposit(double deposite) {
		balance += deposite;
	}
	public void withdraw(double withdraw) {
		balance -= withdraw + 5.0;
	}
	
	public String toString() {
		return "Account "
				+ number
				+ ", Holder: "
				+ holder
				+ ", Balance: $ "
				+ String.format("%.2f", balance);
	}
}
