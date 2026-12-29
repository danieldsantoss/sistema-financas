public class Lancamento {

    String tipo; // RECEITA ou DESPESA
    String descricao;
    double valor;

    public Lancamento(String tipo, String descricao, double valor) {
        this.tipo = tipo;
        this.descricao = descricao;
        this.valor = valor;
    }

    // formato usado para salvar no arquivo
    public String paraLinha() {
        return tipo + ";" + descricao + ";" + valor;
    }
}
