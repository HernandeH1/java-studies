package dataHora;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class app 
{
	
	public static void main(String[] args) 
	{
		//https://docs.oracle.com/javase/jp/17/docs/api/java.base/java/time/format/DateTimeFormatter.html
		DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		LocalDate d01 = LocalDate.now();
		LocalDateTime d02 = LocalDateTime.now();
		Instant d03 = Instant.now(); //This instant in UK ---> the same as GMT and UCT
		
		LocalDate d04 = LocalDate.parse("2026-11-26");
		LocalDateTime d05 = LocalDateTime.parse("2026-11-26T14:07:01.890");
		Instant d06 = Instant.parse("2026-11-26T14:07:01.890Z");
		Instant d07 = Instant.parse("2026-11-26T14:07:01.890-03:00");
		LocalDate d08 = LocalDate.parse("26/11/2026", fmt1);
		LocalDateTime d09 = LocalDateTime.parse("26/11/2026 14:27", fmt2);
		LocalDate d10 = LocalDate.of(2026, 11 , 26);
		
		System.out.println("d01 = " + d01.toString());
		System.out.println("d02 = " + d02.toString());
		System.out.println("d03 = " + d03.toString());
		System.out.println("d04 = " + d04.toString());
		System.out.println("d05 = " + d05.toString());
		System.out.println("d06 = " + d06.toString());
		System.out.println("d07 = " + d07.toString());
		System.out.println("d08 = " + d08.toString());
		System.out.println("d09 = " + d09.toString());
		System.out.println("d10 = " + d10.toString());
		
		LocalDate d11 = LocalDate.parse("2026-11-28");
		System.out.println("d11 = " + d11.format(fmt1));
		System.out.println("d11 = " + fmt1.format(d11)); // Same output.
		System.out.println("d11 = " + d11.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
	}
	
}
