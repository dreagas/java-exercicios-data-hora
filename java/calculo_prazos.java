import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class calculo_prazos {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		DateTimeFormatter fmtDataHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		DateTimeFormatter fmtData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		System.out.print("Data e hora da aprovação do pedido (dd/MM/yyyy HH:mm): ");
		LocalDateTime aprovacao = LocalDateTime.parse(sc.nextLine(), fmtDataHora);

		LocalDateTime limiteCancelamento = aprovacao.plusHours(24);
		LocalDateTime previsaoEnvio = aprovacao.plusDays(2);
		LocalDateTime previsaoEntrega = aprovacao.plusDays(7);
		LocalDateTime fimGarantia = aprovacao.plusYears(1);

		System.out.println();
		System.out.println("RESUMO DOS PRAZOS:");
		System.out.println("Cancelamento gratuito até: " + limiteCancelamento.format(fmtDataHora));
		System.out.println("Previsão de envio:         " + previsaoEnvio.format(fmtData));
		System.out.println("Previsão de entrega:       " + previsaoEntrega.format(fmtData));
		System.out.println("Garantia válida até:       " + fimGarantia.format(fmtData));

		sc.close();
	}
}
