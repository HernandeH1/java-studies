package memoryBehaviorArraysLists;

import java.util.Scanner;

public class mediaaltura {
	public static void main(String[] args) {
		Scanner c = new Scanner(System.in);
		int n = c.nextInt();
		double[] vect = new double[n];
		
		for(int i = 0; i < n; i++) {
			vect[i] = c.nextDouble();
		}
		double sum = 0;
		for(int i = 0; i < n; i++) {
			sum += vect[i];
		}
		double avg = sum / n;
		
		System.out.printf("AVERAGE HIGH: %.2f%n", avg);
		
		c.close();
	}
}
