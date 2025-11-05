public class Execicio1 {
    private static double taxaDolar = 5.10;
    private static double taxaEuro = 5.60;
    public static double realParaDolar(double valor) {
        return valor / taxaDolar;
    }

    public static double dolarParaReal(double valor) {
        return valor * taxaDolar;
    }

    public static double dolarParaEuro(double valor) {
        return valor * (taxaDolar / taxaEuro);
    }

    public static void atualizarTaxas(double novaTaxaDolar, double novaTaxaEuro) {
        taxaDolar = novaTaxaDolar;
        taxaEuro = novaTaxaEuro;
        System.out.println("Taxas atualizadas: Dólar = " + taxaDolar + ", Euro = " + taxaEuro);
    }

    public static void main(String[] args) {
        System.out.println("R$1000 em dólares: $" + realParaDolar(1000));
        System.out.println("$200 em reais: R$" + dolarParaReal(200));
        atualizarTaxas(5.00, 5.50);
        System.out.println("$100 em euros: €" + dolarParaEuro(100));
    }

}
