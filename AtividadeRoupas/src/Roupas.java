public class Roupa {
    // Atributos
    private String marca;
    private String tipo;
    private String tamanho;
    private int quantidade;
    private double valor;

    // Construtor
    public Roupa(String marca, String tipo, String tamanho, int quantidade, double valor) {
        this.marca = marca;
        this.tipo = tipo;
        this.tamanho = tamanho;
        this.quantidade = quantidade;
        this.valor = valor;
    }

    // Getters e Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }


    public double getValorTotalEstoque() {
        return quantidade * valor;
    }


    public void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            this.quantidade += qtd;
        }
    }


    public void removerEstoque(int qtd) {
        if (qtd > 0 && qtd <= quantidade) {
            this.quantidade -= qtd;
        } else {
            System.out.println("Erro: quantidade inválida para remoção!");
        }
    }


    public void exibirInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Tipo: " + tipo);
        System.out.println("Tamanho: " + tamanho);
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.println("Valor unitário: R$ " + valor);
        System.out.println("Valor total em estoque: R$ " + getValorTotalEstoque());
    }
}
