package exercicesChatGPT;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class third {
	public static void main(String[] args) {
	Instant d01 = Instant.parse("2026-12-01T15:30:00Z");
	Instant d02 = Instant.parse("2026-07-21T11:45:00Z");
	System.out.println("---------VALORES ORIGINAIS---------");
	System.out.println(d01);
	System.out.println(d02);
	DateTimeFormatter fmt1 =  DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").withZone(ZoneId.systemDefault());
	System.out.println("---------VARIAVEIS FORMATADAS---------");
	System.out.println("d01 = " + fmt1.format(d01));
	System.out.println("d02 = " + fmt1.format(d02));
	}
}
