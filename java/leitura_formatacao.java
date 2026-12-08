import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class leitura_formatacao {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		DateTimeFormatter fmtData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		DateTimeFormatter fmtDataHoraEntrada = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		DateTimeFormatter fmtDataHoraSaida = DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm");

		System.out.print("Digite sua data de nascimento (dd/MM/yyyy): ");
		LocalDate nascimento = LocalDate.parse(sc.nextLine(), fmtData);

		System.out.print("Digite a data e hora do compromisso (dd/MM/yyyy HH:mm): ");
		LocalDateTime compromisso = LocalDateTime.parse(sc.nextLine(), fmtDataHoraEntrada);

		System.out.println();
		System.out.println("Nascimento (ISO): " + nascimento);
		System.out.println("Dia: " + nascimento.getDayOfMonth()
				+ " | Mês: " + nascimento.getMonthValue()
				+ " | Ano: " + nascimento.getYear());

		System.out.println();
		System.out.println("Compromisso (ISO): " + compromisso);
		System.out.println("Compromisso (BR): " + compromisso.format(fmtDataHoraSaida));
		System.out.println("Dia da semana: " + compromisso.getDayOfWeek());

		sc.close();
	}
}
