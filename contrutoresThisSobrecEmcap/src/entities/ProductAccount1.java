package entities;

public class ProductAccount1 
{
	private int number;
	private String holder;
	private double balance;
	
	//default
	public ProductAccount1(int number, String holder) {
		this.number = number;
		this.holder = holder;
	}
	public ProductAccount1(int number, String holder, double initalDeposit) {
		super();
		this.number = number;
		this.holder = holder;
		deposit(initalDeposit);
	}
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public String getHolder() {
		return holder;
	}
	public void setHolder(String holder) {
		this.holder = holder;
	}
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		balance += amount;
	}
	public void withdraw(double amount) {
		balance -= amount;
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

//How does deposit work?
//Don't substitute balance instead of initialDeposit.
// They brought together for a full meaning.