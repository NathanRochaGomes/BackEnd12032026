import java.time.Year;

// Lista 003 - Exercício 3: Classe Data
public class Data {

    private int mes;
    private int dia;
    private int ano;

    public Data(int mes, int dia, int ano) {
        this.ano = ano; // ano precisa ser definido antes da validação de dia
        setMes(mes);
        setDia(dia);
    }

    public int getMes() { return mes; }
    public void setMes(int mes) {
        if (mes < 1 || mes > 12) {
            System.out.println("Mês inválido (" + mes + "). Definido como 1.");
            this.mes = 1;
        } else {
            this.mes = mes;
        }
    }

    public int getDia() { return dia; }
    public void setDia(int dia) {
        int maxDias = diasNoMes(this.mes, this.ano);
        if (dia < 1 || dia > maxDias) {
            System.out.println("Dia inválido (" + dia + ") para o mês " + this.mes + "/" + this.ano + ". Definido como 1.");
            this.dia = 1;
        } else {
            this.dia = dia;
        }
    }

    public int getAno() { return ano; }
    public void setAno(int ano) {
        this.ano = ano;
        // Revalida o dia após mudança de ano (pode afetar fevereiro em bissexto)
        setDia(this.dia);
    }

    // Retorna a quantidade de dias do mês considerando o ano (bissexto)
    private int diasNoMes(int mes, int ano) {
        return switch (mes) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> Year.isLeap(ano) ? 29 : 28;
            default -> 30;
        };
    }

    public void displayData() {
        System.out.printf("%02d/%02d/%04d%n", dia, mes, ano);
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}

