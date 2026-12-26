package util;

public class Calculator {
	public static final double PI = 3.14159;
	public static double radius;
	//Static independent of the object;
	
	public static double circumference(double radius) {
		return 2 * PI * radius;
	}
	
	public static double volume(double radius) {
		return 4.0 * PI * radius * radius * radius / 3.0;
	}
	
}
// Não é pra colocar "static" na classe Secundária 
// Até pq um membro estático dentro de outro membro estático
// não funciona.