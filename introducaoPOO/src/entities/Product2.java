package entities;

public class Product2 
{
	public String name;
	public double grossSalary;
	public double tax;
	public double percentage;
	public double netSalary() {
		return grossSalary - tax;
	}
	public double increaseSalary(double percentage) {
		 return grossSalary += grossSalary * percentage / 100.0;
	}
	public String toString() {
		return name
				+ ", $ "
				+ String.format("%.2f", netSalary());
	}
}
