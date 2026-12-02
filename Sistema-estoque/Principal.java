

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        // Criando o Scanner para receber os dados do usuário
        Scanner entrada = new Scanner(System.in);

        // Criando dois objetos independentes para representar os produtos
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        // Cadastro inicial dos produtos
        System.out.println("===== CADASTRO DE PRODUTOS =====");

        // Cadastro do primeiro produto
        System.out.println("\nProduto 1");

        System.out.print("Nome: ");
        produto1.nome = entrada.nextLine();

        System.out.print("Preço: ");
        produto1.preco = entrada.nextDouble();

        System.out.print("Quantidade: ");
        produto1.quantidade = entrada.nextInt();

        entrada.nextLine();

        // Cadastro do segundo produto
        System.out.println("\nProduto 2");

        System.out.print("Nome: ");
        produto2.nome = entrada.nextLine();

        System.out.print("Preço: ");
        produto2.preco = entrada.nextDouble();

        System.out.print("Quantidade: ");
        produto2.quantidade = entrada.nextInt();

        // Realizando movimentações no estoque
        System.out.println("\n===== MOVIMENTAÇÃO DO ESTOQUE =====");

        // Adicionando produtos ao estoque do primeiro produto
        System.out.print("Quantidade para adicionar ao "
                + produto1.nome + ": ");
        int adicionar = entrada.nextInt();

        produto1.adicionarEstoque(adicionar);

        // Retirando produtos do estoque do segundo produto
        System.out.print("Quantidade para retirar da "
                + produto2.nome + ": ");
        int retirar = entrada.nextInt();

        produto2.retirarEstoque(retirar);

        // Simulação de desconto no primeiro produto
        System.out.println("\n===== SIMULAÇÃO DE DESCONTO =====");

        System.out.print("Percentual de desconto para "
                + produto1.nome + ": ");

        double desconto = entrada.nextDouble();

        // Calculando o preço com desconto
        double precoDesconto =
                produto1.calcularDesconto(desconto);

        // Exibindo os resultados finais do estoque
        System.out.println("\n===== RESULTADO FINAL =====");

        // Informações do primeiro produto
        System.out.println("\n--- PRODUTO 1 ---");

        produto1.exibirInformacoes();

        // Calculando o valor total em estoque
        System.out.printf("Valor total em estoque: R$ %.2f%n",
                produto1.calcularValorEstoque());

        // Exibindo o preço com desconto
        System.out.printf("Preço com desconto: R$ %.2f%n",
                precoDesconto);

        // Informações do segundo produto
        System.out.println("\n--- PRODUTO 2 ---");

        produto2.exibirInformacoes();

        // Calculando o valor total em estoque
        System.out.printf("Valor total em estoque: R$ %.2f%n",
                produto2.calcularValorEstoque());

        // Finalizando o Scanner
        entrada.close();
    }
}
