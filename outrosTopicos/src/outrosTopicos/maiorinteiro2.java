package outrosTopicos;

import java.util.Scanner;

public class maiorinteiro2 
{
	public static void main(String[] args) 
	{
		 Scanner sc = new Scanner(System.in);
		 int a = sc.nextInt();
		 int b = sc.nextInt();
		 int c = sc.nextInt();
		 
		 int higher = max(a,b,c);
		 showResult(higher);
		 sc.close();
	}
	
	public static int max(int x , int y , int z) 
	{
		int aux;
		
		if(x > y && x > z) 
		{
			aux = x;
		}
		else if( y > z ) 
		{
			aux = y;
		}
		else 
		{
			aux = z;
		}
		
		return aux;
	}
	
	public static void showResult(int value) 
	{
		System.out.println("Higher = " + value);
	}
	
}

//Interesting how we can make the algorithm clearer to read.
