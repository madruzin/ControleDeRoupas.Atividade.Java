public class Main {
    public static void main(String[] args) {
        Roupa r1 = new Roupa("Nike", "Camisa", "M", 10, 199.90);

        r1.exibirInfo();

        System.out.println("\nAdicionando 5 peças ao estoque...");
        r1.adicionarEstoque(5);
        r1.exibirInfo();

        System.out.println("\nRemovendo 8 peças do estoque...");
        r1.removerEstoque(8);
        r1.exibirInfo();

        System.out.println("\nTentando remover 20 peças...");
        r1.removerEstoque(20); // Vai dar erro controlado
    }
}
