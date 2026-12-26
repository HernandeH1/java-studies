package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Student;

public class Program3 
{
	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		try (Scanner sc = new Scanner(System.in))
		{
			Student student = new Student();
			student.name = sc.nextLine();
			student.a = sc.nextDouble();
			student.b = sc.nextDouble();
			student.c = sc.nextDouble();
			
			System.out.printf("FINAL GRADE: %.2f%n", student.finalGrade());
			
			if(student.finalGrade() < 60.0) {
				System.out.println("FAILED");
				System.out.printf("MISSING %.2f POINTS%n", student.missingPoints() );
			}
			else {
				System.out.println("PASS");
			}
			
			
			sc.close();
		}
	}
}
