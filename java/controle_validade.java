import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class controle_validade {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		System.out.print("Informe a data atual de referência (dd/MM/yyyy): ");
		LocalDate dataAtual = LocalDate.parse(sc.nextLine(), fmt);

		System.out.print("Quantos produtos deseja cadastrar? ");
		int n = sc.nextInt();
		sc.nextLine();

		List<Produto> produtos = new ArrayList<>();

		for (int i = 1; i <= n; i++) {
			System.out.println();
			System.out.println("Produto #" + i + ":");
			System.out.print("Nome: ");
			String nome = sc.nextLine();
			System.out.print("Data de fabricação (dd/MM/yyyy): ");
			LocalDate dataFabricacao = LocalDate.parse(sc.nextLine(), fmt);
			System.out.print("Dias de validade: ");
			int diasValidade = sc.nextInt();
			sc.nextLine();

			produtos.add(new Produto(nome, dataFabricacao, diasValidade));
		}

		System.out.println();
		System.out.println("RELATÓRIO DE VALIDADE (Referência: " + dataAtual.format(fmt) + "):");

		for (Produto p : produtos) {
			LocalDate validade = p.getDataValidade();
			long diferencaDias = ChronoUnit.DAYS.between(dataAtual, validade);

			String status;
			if (diferencaDias < 0) {
				status = "VENCIDO (há " + Math.abs(diferencaDias) + " dia(s))";
			} else if (diferencaDias == 0) {
				status = "VENCE EM BREVE (vence hoje)";
			} else if (diferencaDias <= 7) {
				status = "VENCE EM BREVE (faltam " + diferencaDias + " dia(s))";
			} else {
				status = "DENTRO DO PRAZO (faltam " + diferencaDias + " dia(s))";
			}

			System.out.println(p.getNome()
					+ " | Validade: " + validade.format(fmt)
					+ " | Status: " + status);
		}

		sc.close();
	}
}

/*
 * Dica de organização OO: em um projeto maior (como no Eclipse),
 * esta classe normalmente ficaria em um arquivo separado dentro do pacote "entities".
 */
class Produto {

	private String nome;
	private LocalDate dataFabricacao;
	private Integer diasValidade;

	public Produto(String nome, LocalDate dataFabricacao, Integer diasValidade) {
		this.nome = nome;
		this.dataFabricacao = dataFabricacao;
		this.diasValidade = diasValidade;
	}

	public String getNome() {
		return nome;
	}

	public LocalDate getDataFabricacao() {
		return dataFabricacao;
	}

	public Integer getDiasValidade() {
		return diasValidade;
	}

	public LocalDate getDataValidade() {
		return dataFabricacao.plusDays(diasValidade);
	}
}
