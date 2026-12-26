package exercicesChatGPT;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class first {
	public static void main(String[] args) {
		System.out.println("------------------------");
		LocalDate d01 = LocalDate.parse("2026-05-15");
		LocalDate d02 = LocalDate.parse("2026-12-25");
		LocalDate d03 = LocalDate.parse("2027-01-01");
		
		DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		System.out.println("------------------------");
		System.out.println("d01 = " + d01.format(fmt1));
		System.out.println("d02 = " + d02.format(fmt1));
		System.out.println("d03 = " + d03.format(fmt1));
	}
}
