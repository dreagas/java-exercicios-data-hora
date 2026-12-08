import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class fusos_horarios {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

		System.out.print("Digite o instante UTC (ISO 8601): ");
		Instant instanteGlobal = Instant.parse(sc.nextLine());

		LocalDateTime saoPaulo = LocalDateTime.ofInstant(instanteGlobal, ZoneId.of("America/Sao_Paulo"));
		LocalDateTime novaYork = LocalDateTime.ofInstant(instanteGlobal, ZoneId.of("America/New_York"));
		LocalDateTime lisboa = LocalDateTime.ofInstant(instanteGlobal, ZoneId.of("Europe/Lisbon"));
		LocalDateTime toquio = LocalDateTime.ofInstant(instanteGlobal, ZoneId.of("Asia/Tokyo"));

		System.out.println();
		System.out.println("São Paulo: " + saoPaulo.format(fmt));
		System.out.println("Nova York: " + novaYork.format(fmt));
		System.out.println("Lisboa:    " + lisboa.format(fmt));
		System.out.println("Tóquio:    " + toquio.format(fmt));

		sc.close();
	}
}
