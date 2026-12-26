package entities;

public class Product 
{
	public String name;
	public double price;
	public int quantity;
	
	public Product() {
		
	}
	
	// It's recommended to put - Constructors - after - Attributes -.
	
	public Product(String name, double price, int quantity) {
		this.name = name;
		this.price = price;
		this.quantity= quantity;
	}
	
	public Product(String name, double price) {
		this.name = name;
		this.price = price;
		
	}
	

	public double totalValueInStock() 
	{
		return price * quantity;
	}
	public void addProducts(int quantity) 
	{
		this.quantity += quantity; 
		
		// Reference to the own object.
		// Pass the object as an argument in methods and attributes calls
		//Serve para que não haja ambiguidade entre atributos e parâmetros.
	}
	public void removeProducts(int quantity) 
	{
		this.quantity -= quantity; 
	}
	public String toString() {
		return name 
				+ ", $ "
				+ String.format("%.2f", price)
				+ ", "
				+ quantity
				+ " units, Total: $ "
				+ String.format("%.2f", totalValueInStock() );
				
		//toString para exibir todos os dados na tela.
		
	}
}
