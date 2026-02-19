import java.util.Scanner;

public class Coffee {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double preco = 0;
        double percentualDesconto = 0;
        boolean opcaoValida;

        System.out.println("--- Bem-vindo ao Coffee Dev! ---");

        opcaoValida = false;
        while (!opcaoValida) {
            System.out.println("\nEscolha o tamanho: (P) Pequeno, (M) Médio, (G) Grande");
            String tamanho = leitor.nextLine().toUpperCase();
            switch (tamanho) {
                case "P" -> { preco += 2.50; opcaoValida = true; }
                case "M" -> { preco += 4.00; opcaoValida = true; }
                case "G" -> { preco += 5.50; opcaoValida = true; }
                default  -> System.out.println("(!) Erro: Digite apenas P, M ou G.");
            }
        }

        opcaoValida = false;
        while (!opcaoValida) {
            System.out.println("\nEscolha o tipo: (E) Expresso, (C) Cappuccino, (L) Latte");
            String tipo = leitor.nextLine().toUpperCase();
            switch (tipo) {
                case "E" -> { preco += 2.50; opcaoValida = true; }
                case "C" -> { preco += 2.70; opcaoValida = true; }
                case "L" -> { preco += 3.00; opcaoValida = true; }
                default  -> System.out.println("(!) Erro: Digite apenas E, C ou L.");
            }
        }
        boolean escolhendoAdicionais = true;
        double precoAdicionais = 0;

        while (escolhendoAdicionais) {
            System.out.println("\nDeseja algum adicional? (1) Canela [+ R$0,50], (2) Chantilly [+ R$1,50], (0) Finalizar Adicionais");
            String escolhaExtra = leitor.nextLine();

            switch (escolhaExtra) {
                case "1" -> {
                    precoAdicionais += 0.50;
                    System.out.println("-> Canela adicionada!");
                }
                case "2" -> {
                    precoAdicionais += 1.50;
                    System.out.println("-> Chantilly adicionado!");
                }
                case "0" -> {
                    escolhendoAdicionais = false; // Isso faz o while parar
                }
                default -> System.out.println("(!) Opção inválida, escolha 1, 2 ou 0 para finalizar.");
            }
        }

        preco += precoAdicionais;

        opcaoValida = false;
        while (!opcaoValida) {
            System.out.println("\nForma de pagamento: (1) Cartão, (2) PIX [3% off], (3) Dinheiro [5% off]");
            String pagamento = leitor.nextLine();
            switch (pagamento) {
                case "1" -> { percentualDesconto = 0.0;  opcaoValida = true; }
                case "2" -> { percentualDesconto = 0.03; opcaoValida = true; }
                case "3" -> { percentualDesconto = 0.05; opcaoValida = true; }
                default  -> System.out.println("(!) Erro: Escolha 1, 2 ou 3.");
            }
        }

        double valorDesconto = preco * percentualDesconto;
        double valorFinal = preco - valorDesconto;

        System.out.println("\n========================");
        System.out.printf("Subtotal:      R$ %.2f\n", preco);
        System.out.printf("Desconto:      R$ %.2f\n", valorDesconto);
        System.out.printf("TOTAL A PAGAR: R$ %.2f\n", valorFinal);
        System.out.println("========================");

        System.out.println("Obrigado e Volte Sempre!");

        leitor.close();
    }
}