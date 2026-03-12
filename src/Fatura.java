public class Fatura {
    private String numero;
    private String descricao;
    private Integer quantidade;
    private Double precoitem;

    public Fatura(String numero, String descricao, Integer quantidade, Double precoitem) {
        this.numero = numero;
        this.descricao = descricao;
        setQuantidade(quantidade);
        setPrecoitem(precoitem);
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
        // Validação: quantidade não pode ser negativa
        if (quantidade < 0) {
            System.out.println("Quantidade inválida (" + quantidade + "). Definida como 0.");
            this.quantidade = 0;
        } else {
            this.quantidade = quantidade;
        }
    }

    public Double getPrecoitem() {
        return precoitem;
    }

    public void setPrecoitem(Double precoitem) {
        // Validação: preço não pode ser negativo
        if (precoitem < 0) {
            System.out.println("Preço inválido (" + precoitem + "). Definido como 0.0.");
            this.precoitem = 0.0;
        } else {
            this.precoitem = precoitem;
        }
    }

    // --- Lista 3: Método getValorFatura ---

    public double getValorFatura() {
        return quantidade * precoitem;
    }

    @Override
    public String toString() {
        return String.format(
            "Fatura [Número: %s | Descrição: %s | Quantidade: %d | Preço unitário: R$ %.2f | Total: R$ %.2f]",
            numero, descricao, quantidade, precoitem, getValorFatura()
        );
    }
}
