// Lista 003 - Exercício 1: Teste da Classe Fatura
public class FaturaTeste {

    public static void main(String[] args) {

        // Fatura 1 - valores válidos
        Fatura f1 = new Fatura("001", "Teclado Mecânico", 2, 350.00);
        System.out.println(f1);
        System.out.printf("Total da fatura 1: R$ %.2f%n%n", f1.getTotalFatura());

        // Fatura 2 - valores válidos
        Fatura f2 = new Fatura("002", "Monitor 24 polegadas", 1, 1200.00);
        System.out.println(f2);
        System.out.printf("Total da fatura 2: R$ %.2f%n%n", f2.getTotalFatura());

        // Fatura 3 - testando valores inválidos (negativos)
        System.out.println("--- Testando valores inválidos ---");
        Fatura f3 = new Fatura("003", "Produto inválido", -5, -99.90);
        System.out.println(f3);
        System.out.printf("Total da fatura 3 (valores corrigidos): R$ %.2f%n", f3.getTotalFatura());
    }
}

