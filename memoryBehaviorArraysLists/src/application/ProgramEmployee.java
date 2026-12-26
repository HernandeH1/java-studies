package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Employee;

public class ProgramEmployee {
	private static Scanner c;
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		c = new Scanner(System.in);
		
		List<Employee> list = new ArrayList<>();
		
		System.out.print("How many employees will be registered? ");
		int N = c.nextInt();
		
		for(int i = 0; i < N; i++) {
			System.out.println();
			System.out.println("Employee #" + (i + 1) + ": ");
			System.out.print("Id: ");
			Integer id = c.nextInt();
			System.out.print("Name: ");
			c.nextLine();
			String name = c.nextLine();
			System.out.print("Salary: ");
			Double salary = c.nextDouble();
			
			Employee emp = new Employee(id, name, salary);
			list.add(emp);
			
		}
		
		System.out.println();
		System.out.print("Enter the employee id that will have salary increase: ");
		int idSalary = c.nextInt();
		
		Employee emp = list.stream().filter(x -> x.getId() == idSalary).findFirst().orElse(null);
		
		if(emp == null) {
			System.out.print("This id does not exist!");
		}
		else {
			System.out.print("Enter the percentage: ");
			Double percentage = c.nextDouble();
			emp.increaseSalary(percentage);
		}
		
		System.out.println();
		System.out.println("List of employees:");
		for(Employee e: list) {
			System.out.println(e);
		}
	}
}
