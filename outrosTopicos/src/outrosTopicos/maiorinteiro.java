package outrosTopicos;

import java.util.Scanner;

public class maiorinteiro {
	public static void main(String[] args) 
	{
		try (Scanner sc = new Scanner(System.in)) {
			int a = sc.nextInt();
			int b = sc.nextInt();
			int c = sc.nextInt();
			
			//delegar de forma a deixar o programa mais enxuto.
			
			if(a - b > 0 && a - c > 0) 
			{
				System.out.println("Higher = "+ a);
			}
			else if(b - a > 0 && b - c > 0) 
			{
				System.out.println("Higher = "+ b);
			}
			else 
			{
				System.out.println("Higher =  "+ c);
			}
		}
	}
}
