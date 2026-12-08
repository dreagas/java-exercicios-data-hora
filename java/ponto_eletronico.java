import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ponto_eletronico {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

		System.out.print("Entrada (dd/MM/yyyy HH:mm): ");
		LocalDateTime entrada = LocalDateTime.parse(sc.nextLine(), fmt);

		System.out.print("Saída para almoço (dd/MM/yyyy HH:mm): ");
		LocalDateTime saidaAlmoco = LocalDateTime.parse(sc.nextLine(), fmt);

		System.out.print("Retorno do almoço (dd/MM/yyyy HH:mm): ");
		LocalDateTime retornoAlmoco = LocalDateTime.parse(sc.nextLine(), fmt);

		System.out.print("Saída final (dd/MM/yyyy HH:mm): ");
		LocalDateTime saidaFinal = LocalDateTime.parse(sc.nextLine(), fmt);

		Duration primeiroTurno = Duration.between(entrada, saidaAlmoco);
		Duration segundoTurno = Duration.between(retornoAlmoco, saidaFinal);
		Duration tempoAlmoco = Duration.between(saidaAlmoco, retornoAlmoco);

		long totalTrabalhadoMin = primeiroTurno.plus(segundoTurno).toMinutes();
		long almocoMin = tempoAlmoco.toMinutes();
		long jornadaPadraoMin = 8 * 60;
		long saldoMin = totalTrabalhadoMin - jornadaPadraoMin;

		System.out.println();
		System.out.printf("Tempo trabalhado: %dh %02dmin%n", totalTrabalhadoMin / 60, totalTrabalhadoMin % 60);
		System.out.printf("Tempo de almoço:  %dh %02dmin%n", almocoMin / 60, almocoMin % 60);

		if (saldoMin > 0) {
			System.out.printf("Saldo do dia:     +%dh %02dmin (Hora extra)%n", saldoMin / 60, saldoMin % 60);
		} else if (saldoMin < 0) {
			long debito = Math.abs(saldoMin);
			System.out.printf("Saldo do dia:     -%dh %02dmin (Débito de horas)%n", debito / 60, debito % 60);
		} else {
			System.out.println("Saldo do dia:     0h 00min (Jornada cumprida exatamente)");
		}

		sc.close();
	}
}
