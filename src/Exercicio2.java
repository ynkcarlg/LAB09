public class Exercicio2 {
}
    private static final double ALIQUOTA_IRRF = 0.15;
    private static final double ALIQUOTA_ICMS = 0.18;
    private static final double ALIQUOTA_ISS = 0.05;

    public static double calcularIRRF(double valorBase) {
        return valorBase * ALIQUOTA_IRRF;
    }

    public static double calcularICMS(double valorBase) {
        return valorBase * ALIQUOTA_ICMS;
    }

    public static double calcularISS(double valorBase) {
        return valorBase * ALIQUOTA_ISS;
    }

    public static void main(String[] args) {
        double valor = 1000.0;
        System.out.println("IRRF sobre R$" + valor + ": R$" + calcularIRRF(valor));
        System.out.println("ICMS sobre R$" + valor + ": R$" + calcularICMS(valor));
        System.out.println("ISS sobre R$" + valor + ": R$" + calcularISS(valor));
    }


