// Lista 003 - Exercício 2: Classe Empregado
public class Empregado {

    private String nome;
    private String sobrenome;
    private Double salarioMensal;

    public Empregado(String nome, String sobrenome, Double salarioMensal) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        setSalarioMensal(salarioMensal);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }

    public Double getSalarioMensal() { return salarioMensal; }
    public void setSalarioMensal(Double salarioMensal) {
        if (salarioMensal < 0) {
            System.out.println("Salário inválido. Definido como 0.0.");
            this.salarioMensal = 0.0;
        } else {
            this.salarioMensal = salarioMensal;
        }
    }

    // Salário anual = salário mensal * 13 (inclui décimo terceiro)
    public double getSalarioAnual() {
        return salarioMensal * 13;
    }

    @Override
    public String toString() {
        return String.format("Empregado: %s %s | Salário mensal: R$ %.2f | Salário anual: R$ %.2f",
                nome, sobrenome, salarioMensal, getSalarioAnual());
    }
}

