// Lista 003 - Exercício 2: Teste da Classe Empregado
public class EmpregadoTeste {

    public static void main(String[] args) {

        Empregado e1 = new Empregado("Ana", "Souza", 4500.00);
        Empregado e2 = new Empregado("Bruno", "Lima", 7200.00);


        System.out.println("=== Salários antes do aumento ===");
        System.out.println(e1);
        System.out.println(e2);


        e1.setSalarioMensal(e1.getSalarioMensal() * 1.10);
        e2.setSalarioMensal(e2.getSalarioMensal() * 1.10);


        System.out.println("\n=== Salários após aumento de 10% ===");
        System.out.println(e1);
        System.out.println(e2);
    }
}

