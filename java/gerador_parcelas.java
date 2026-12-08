import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class gerador_parcelas {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		System.out.print("Data da compra (dd/MM/yyyy): ");
		LocalDate dataCompra = LocalDate.parse(sc.nextLine(), fmt);

		System.out.print("Valor total: ");
		double valorTotal = sc.nextDouble();

		System.out.print("Número de parcelas: ");
		int n = sc.nextInt();
		sc.nextLine();

		List<Parcela> parcelas = new ArrayList<>();
		double valorParcela = valorTotal / n;

		for (int i = 1; i <= n; i++) {
			LocalDate vencimento = dataCompra.plusMonths(i);
			parcelas.add(new Parcela(i, vencimento, valorParcela));
		}

		System.out.println();
		System.out.println("PARCELAS:");
		for (Parcela p : parcelas) {
			System.out.println(p);
		}

		System.out.println();
		System.out.print("Informe a data de pagamento da 1ª parcela (dd/MM/yyyy): ");
		LocalDate dataPagamento = LocalDate.parse(sc.nextLine(), fmt);

		Parcela primeira = parcelas.get(0);

		if (dataPagamento.isAfter(primeira.getDataVencimento())) {
			long diasAtraso = ChronoUnit.DAYS.between(primeira.getDataVencimento(), dataPagamento);
			double valorAtualizado = primeira.getValor() * 1.02 + (diasAtraso * 1.00);
			System.out.println("Pagamento atrasado em " + diasAtraso + " dia(s).");
			System.out.printf("Valor atualizado com multa: R$ %.2f%n", valorAtualizado);
		} else {
			System.out.println("Pagamento em dia!");
			System.out.printf("Valor a pagar: R$ %.2f%n", primeira.getValor());
		}

		sc.close();
	}
}

/*
 * Dica de organização OO: em um projeto maior (como no Eclipse),
 * esta classe normalmente ficaria em um arquivo separado dentro do pacote "entities".
 */
class Parcela {

	private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	private Integer numero;
	private LocalDate dataVencimento;
	private Double valor;

	public Parcela(Integer numero, LocalDate dataVencimento, Double valor) {
		this.numero = numero;
		this.dataVencimento = dataVencimento;
		this.valor = valor;
	}

	public Integer getNumero() {
		return numero;
	}

	public LocalDate getDataVencimento() {
		return dataVencimento;
	}

	public Double getValor() {
		return valor;
	}

	@Override
	public String toString() {
		return String.format("Parcela #%d - %s - R$ %.2f", numero, dataVencimento.format(FMT), valor);
	}
}
