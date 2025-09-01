public class Main {
    public static void main(String[] args) {
        // Usando construtor completo
        System.out.println("=== Criando Roupa com construtor completo ===");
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

        // Usando construtor sobrecarregado
        System.out.println("\n=== Criando Roupa com construtor sobrecarregado (valores padrão) ===");
        Roupa r2 = new Roupa("Adidas", "Calça", "G");
        r2.exibirInfo();

        System.out.println("\nAdicionando 3 peças ao estoque de r2...");
        r2.adicionarEstoque(3);
        r2.setValor(149.90); // Definindo valor depois
        r2.exibirInfo();
    }
}
