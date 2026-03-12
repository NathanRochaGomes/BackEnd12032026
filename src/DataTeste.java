// Lista 003 - Exercício 3: Teste da Classe Data
public class DataTeste {

    public static void main(String[] args) {

        System.out.println("=== Datas válidas ===");

        Data d1 = new Data(3, 12, 2026);   // data de hoje
        Data d2 = new Data(12, 25, 2025);  // natal
        Data d3 = new Data(2, 29, 2024);   // 2024 é bissexto

        System.out.print("Data 1: "); d1.displayData();
        System.out.print("Data 2: "); d2.displayData();
        System.out.print("Data 3 (29/02 em ano bissexto): "); d3.displayData();

        System.out.println("\n=== Datas inválidas ===");

        // Mês inválido
        Data d4 = new Data(13, 10, 2026);

        // Dia inválido para o mês
        Data d5 = new Data(2, 30, 2026);   // fevereiro não tem dia 30


        Data d6 = new Data(2, 29, 2025);

        System.out.print("Data 4 (mês 13 → corrigido): "); d4.displayData();
        System.out.print("Data 5 (30/02 → corrigido):  "); d5.displayData();
        System.out.print("Data 6 (29/02/2025 → corrigido): "); d6.displayData();
    }
}

