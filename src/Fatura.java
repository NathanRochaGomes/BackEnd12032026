public class Fatura {
    private String numero;
    private String descricao;
    private Integer quantidade;
    private Double precoPorItem;

    public Fatura(String numero, String descricao, Integer quantidade, Double precoPorItem) {
        this.numero = numero;
        this.descricao = descricao;
        setQuantidade(quantidade);
        setPrecoPorItem(precoPorItem);
    }

    // --- Lista 2: Getters e Setters ---

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        if (quantidade < 0) {
            System.out.println("Quantidade inválida (" + quantidade + "). Definida como 0.");
            this.quantidade = 0;
        } else {
            this.quantidade = quantidade;
        }
    }

    public Double getPrecoPorItem() {
        return precoPorItem;
    }

    public void setPrecoPorItem(Double precoPorItem) {
        if (precoPorItem < 0) {
            System.out.println("Preço inválido (" + precoPorItem + "). Definido como 0.0.");
            this.precoPorItem = 0.0;
        } else {
            this.precoPorItem = precoPorItem;
        }
    }

    // --- Lista 3: Método getTotalFatura ---

    public double getTotalFatura() {
        return quantidade * precoPorItem;
    }

    @Override
    public String toString() {
        return String.format(
            "Fatura [Número: %s | Descrição: %s | Quantidade: %d | Preço unitário: R$ %.2f | Total: R$ %.2f]",
            numero, descricao, quantidade, precoPorItem, getTotalFatura()
        );
    }
}
