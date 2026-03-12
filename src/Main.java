import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

// Lista 002 - Geradores
public class Main {

    public static void main(String[] args) {

        Random random = new Random();

        // =============================================
        // Exercício 1: Gerador de Senhas
        // =============================================
        System.out.println("=== Exercício 1: Gerador de Senhas ===");

        List<Character> caracteres = new ArrayList<>();
        for (char c = 'a'; c <= 'z'; c++) caracteres.add(c);
        for (char c = 'A'; c <= 'Z'; c++) caracteres.add(c);
        for (char c = '0'; c <= '9'; c++) caracteres.add(c);

        StringBuilder senha = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            senha.append(caracteres.get(random.nextInt(caracteres.size())));
        }
        System.out.println("Senha gerada: " + senha);

        // =============================================
        // Exercício 2: Gerador de Jogador
        // =============================================
        System.out.println("\n=== Exercício 2: Gerador de Jogador ===");

        String[] nomes      = {"Carlos", "Lucas", "Gabriel", "Rafael", "Thiago", "Cássio", "Neymar", "João"};
        String[] sobrenomes = {"Silva", "Santos", "Oliveira", "Ramos", "Alves", "Costa", "Ferreira", "Lima"};
        String[] posicoes   = {"goleiro", "zagueiro", "lateral", "volante", "meia", "atacante"};
        String[] times      = {"Corinthians", "Flamengo", "São Paulo", "Palmeiras", "Grêmio", "Santos", "Atlético-MG"};

        String nome      = nomes[random.nextInt(nomes.length)];
        String sobrenome = sobrenomes[random.nextInt(sobrenomes.length)];
        String posicao   = posicoes[random.nextInt(posicoes.length)];
        String time      = times[random.nextInt(times.length)];
        int idade        = 18 + random.nextInt(23); // 18 a 40 anos

        System.out.printf("%s %s é um futebolista brasileiro de %d anos que atua como %s. Atualmente defende o %s.%n",
                nome, sobrenome, idade, posicao, time);

        // =============================================
        // Exercício 3: Gerador de Filmes
        // =============================================
        System.out.println("\n=== Exercício 3: Gerador de Filmes ===");

        String[] titulos = {
            "A Jornada Estelar", "O Último Herói", "Amor em Paris",
            "O Código da Vida", "Nas Sombras", "Além do Horizonte",
            "Batalha Final", "O Segredo do Tempo"
        };
        String[] generos = {"Ação", "Comédia", "Drama", "Ficção Científica", "Terror", "Romance", "Aventura"};

        Scanner scanner = new Scanner(System.in);
        System.out.print("Quantos filmes deseja gerar? ");
        int quantidade = scanner.nextInt();

        System.out.println();
        for (int i = 0; i < quantidade; i++) {
            String titulo  = titulos[random.nextInt(titulos.length)];
            String genero  = generos[random.nextInt(generos.length)];
            int duracao    = 80 + random.nextInt(101); // 80 a 180 minutos
            System.out.printf("\"%s\" é um filme de %s com duração de %d minutos.%n", titulo, genero, duracao);
        }

        scanner.close();
    }
}