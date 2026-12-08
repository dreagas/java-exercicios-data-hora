import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class sistema_legado_date {

	public static void main(String[] args) throws ParseException {

		Scanner sc = new Scanner(System.in);

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

		System.out.print("Digite a data e hora (dd/MM/yyyy HH:mm:ss): ");
		Date dataOriginal = sdf.parse(sc.nextLine());

		Calendar cal = Calendar.getInstance();
		cal.setTime(dataOriginal);
		cal.add(Calendar.DAY_OF_MONTH, 2);
		cal.add(Calendar.HOUR_OF_DAY, 4);

		Date dataAlterada = cal.getTime();
		int mes = 1 + cal.get(Calendar.MONTH);

		System.out.println();
		System.out.println("Data original:    " + sdf.format(dataOriginal));
		System.out.println("Data alterada:    " + sdf.format(dataAlterada));
		System.out.println("Mês da nova data: " + mes);

		sc.close();
	}
}
