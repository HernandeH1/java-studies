package exercicesChatGPT;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class second {
	public static void main(String[] args) {
		LocalDateTime d01 = LocalDateTime.parse("2026-12-01T14:30:00");
		LocalDateTime d02 = LocalDateTime.parse("2026-12-01T14:30:00");
		
		System.out.println("-----------------------------------------");
		System.out.println(d01);
		System.out.println(d02);
		
		DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		System.out.println("-----------------------------------------");
		System.out.println("d01 = " + d01.format(fmt1));
		System.out.println("d02 = " + d02.format(fmt1));
		System.out.println("d01 = " + d01.format(fmt2));
		System.out.println("d02 = " + d02.format(fmt2));
		
	}
}
