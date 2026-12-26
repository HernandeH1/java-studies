package outrosTopicos;

import java.util.Scanner;

public class operadorbitwise 
{
	public static void main(String[] args) 
	{
		try (Scanner sc = new Scanner(System.in)) {
			int mask = 0b100000; //---mask eh um numero binario.---
			int n = sc.nextInt();
			
			if((n & mask)!= 0) // ---se atentar com os parênteses.---
			{
				System.out.println("6th bit is true!");
			}
			else 
			{
				System.out.println("6th bit is false!");
			}
		}
	}
}
