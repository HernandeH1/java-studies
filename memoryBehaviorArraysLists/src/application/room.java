package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Productroom;

public class room 
{
	private static Scanner c;
	public static void main(String[] args) 
	{
	Locale.setDefault(Locale.US);
	c = new Scanner(System.in);
	Productroom[] vect = new Productroom[10];
	System.out.print("How many rooms will be rented? ");
	int n = c.nextInt();
	
		for(int i = 1; i <= n; i++) 
		{
			System.out.println();
			System.out.println("RENTH #" + i + ":");
			System.out.print("Name: ");
			c.nextLine();
			String name = c.nextLine(); //limpar quebra de linha.
			System.out.print("Email: ");
			String email = c.next(); //sem espaços, ent so o next.
			System.out.print("Room: ");
			int roomNumber = c.nextInt();
			vect[roomNumber] = new Productroom(name, email);
		}
		System.out.println();
		System.out.println("Busy rooms:");
		for(int i = 0; i < 10; i++) {
			if(vect[i] != null) {
			System.out.println(i + ": " + vect[i]);
			}
		}
		c.close();
    }
}
