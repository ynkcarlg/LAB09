import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Exercicio4 {
    public static String formatarData(LocalDate data, String padrao) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(padrao);
        return data.format(formatter);
    }

    public static long diferencaEmDias(LocalDate data1, LocalDate data2) {
        return ChronoUnit.DAYS.between(data1, data2);
    }

    public static boolean ehAnoBissexto(int ano) {
        return java.time.Year.isLeap(ano);
    }

    public static void main(String[] args) {
        LocalDate hoje = LocalDate.now();
        LocalDate futuro = LocalDate.of(2026, 1, 1);

        System.out.println("Data formatada: " + formatarData(hoje, "dd/MM/yyyy"));
        System.out.println("Dias até 2026: " + diferencaEmDias(hoje, futuro));
        System.out.println("2024 é bissexto? " + ehAnoBissexto(2024));
    }

}
