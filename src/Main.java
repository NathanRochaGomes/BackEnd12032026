public class Main {

    public static void main(String[] args) {

        // =============================================
        // Lista 1 - Trabalhando com Strings em Fatura
        // =============================================
        System.out.println("=== Lista 1 ===");
        Fatura dezembro = new Fatura("1234", "Compra de itens diversos", 5, 10.0);

        if (dezembro.getDescricao().contains("cabum")) {
            System.out.println("A descrição contém a palavra 'cabum'.");
        } else {
            System.out.println("A descrição não contém a palavra 'cabum'.");
        }

        // =============================================
        // Lista 2 - Getters e Setters com validação
        // =============================================
        System.out.println("\n=== Lista 2 ===");

        // Lendo valores com getters
        System.out.println("Número da fatura : " + dezembro.getNumero());
        System.out.println("Descrição        : " + dezembro.getDescricao());
        System.out.println("Quantidade       : " + dezembro.getQuantidade());
        System.out.println("Preço unitário   : R$ " + dezembro.getPrecoitem());

        // Testando setters com valores válidos
        dezembro.setDescricao("Compra de eletrônicos");
        dezembro.setQuantidade(3);
        dezembro.setPrecoitem(250.0);
        System.out.println("\nApós atualização com setters:");
        System.out.println("Descrição  : " + dezembro.getDescricao());
        System.out.println("Quantidade : " + dezembro.getQuantidade());
        System.out.println("Preço      : R$ " + dezembro.getPrecoitem());

        // Testando validação (valores negativos)
        System.out.println("\nTestando validação:");
        dezembro.setQuantidade(-2);
        dezembro.setPrecoitem(-50.0);
        System.out.println("Quantidade após valor negativo : " + dezembro.getQuantidade());
        System.out.println("Preço após valor negativo      : R$ " + dezembro.getPrecoitem());

        // =============================================
        // Lista 3 - Método getValorFatura
        // =============================================
        System.out.println("\n=== Lista 3 ===");

        Fatura janeiro = new Fatura("5678", "Material de escritório", 10, 35.50);
        System.out.println(janeiro);
        System.out.printf("Valor total da fatura: R$ %.2f%n", janeiro.getValorFatura());

        // Testando com quantidade inválida
        Fatura faturaInvalida = new Fatura("9999", "Teste inválido", -3, 20.0);
        System.out.println(faturaInvalida);
        System.out.printf("Valor total (com quantidade inválida): R$ %.2f%n", faturaInvalida.getValorFatura());
    }
}