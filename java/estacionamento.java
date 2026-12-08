import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class estacionamento {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

		System.out.print("Entrada (dd/MM/yyyy HH:mm): ");
		LocalDateTime entrada = LocalDateTime.parse(sc.nextLine(), fmt);

		System.out.print("Saída (dd/MM/yyyy HH:mm): ");
		LocalDateTime saida = LocalDateTime.parse(sc.nextLine(), fmt);

		Duration duracao = Duration.between(entrada, saida);
		long totalMinutos = duracao.toMinutes();
		long horas = totalMinutos / 60;
		long minutos = totalMinutos % 60;

		System.out.println();
		System.out.println("Permanência: " + horas + " horas e " + minutos + " minutos");

		if (totalMinutos <= 15) {
			System.out.println("Valor a pagar: R$ 0.00 (Grátis)");
		} else {
			long horasCobradas = (long) Math.ceil(totalMinutos / 60.0);
			double valor = 10.0 + (horasCobradas - 1) * 5.0;
			System.out.printf("Valor a pagar: R$ %.2f%n", valor);
		}

		sc.close();
	}
}
