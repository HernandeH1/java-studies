package util;

public class CurrencyConverter {
	public static double dollar;
	public static double quantity;
	public static double amount(final double dollar, double quantity) {
		return dollar * quantity + 6.0/100.0 * (dollar * quantity);
	}
}

