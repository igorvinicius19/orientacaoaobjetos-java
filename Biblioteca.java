

import java.util.Scanner;

public class Biblioteca {

    public static void main(String[] args) {

        // Criando o Scanner para receber os dados do usuário
        Scanner entrada = new Scanner(System.in);

        // Criando três objetos independentes para representar os livros
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();
        Livro livro3 = new Livro();

        // Cadastro inicial dos livros
        System.out.println("===== CADASTRO DE LIVROS =====");

        // Cadastro do primeiro livro
        System.out.println("\nLivro 1");

        System.out.print("Título: ");
        livro1.titulo = entrada.nextLine();

        System.out.print("Autor: ");
        livro1.autor = entrada.nextLine();

        System.out.print("Ano de publicação: ");
        livro1.ano = entrada.nextInt();

        System.out.print("Quantidade disponível: ");
        livro1.quantidade = entrada.nextInt();
        entrada.nextLine();

        // Cadastro do segundo livro
        System.out.println("\nLivro 2");

        System.out.print("Título: ");
        livro2.titulo = entrada.nextLine();

        System.out.print("Autor: ");
        livro2.autor = entrada.nextLine();

        System.out.print("Ano de publicação: ");
        livro2.ano = entrada.nextInt();

        System.out.print("Quantidade disponível: ");
        livro2.quantidade = entrada.nextInt();
        entrada.nextLine();

        // Cadastro do terceiro livro
        System.out.println("\nLivro 3");

        System.out.print("Título: ");
        livro3.titulo = entrada.nextLine();

        System.out.print("Autor: ");
        livro3.autor = entrada.nextLine();

        System.out.print("Ano de publicação: ");
        livro3.ano = entrada.nextInt();

        System.out.print("Quantidade disponível: ");
        livro3.quantidade = entrada.nextInt();

        int opcao;

        // Estrutura de repetição para manter o menu funcionando
        do {

            // Exibindo as opções do menu principal
            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1 - Consultar livros");
            System.out.println("2 - Registrar empréstimo");
            System.out.println("3 - Registrar devolução");
            System.out.println("4 - Consultar disponibilidade");
            System.out.println("5 - Consultar total de exemplares");
            System.out.println("6 - Verificar livros com poucos exemplares");
            System.out.println("0 - Encerrar");
            System.out.print("Escolha uma opção: ");

            opcao = entrada.nextInt();

            // Operações que precisam selecionar um livro
            if (opcao >= 2 && opcao <= 4) {

                System.out.println("\nSelecione o livro:");
                System.out.println("1 - " + livro1.titulo);
                System.out.println("2 - " + livro2.titulo);
                System.out.println("3 - " + livro3.titulo);
                System.out.print("Livro: ");

                int escolha = entrada.nextInt();

                // Variável que receberá o livro selecionado
                Livro selecionado = null;

                // Identificando o livro escolhido
                if (escolha == 1) {
                    selecionado = livro1;
                } else if (escolha == 2) {
                    selecionado = livro2;
                } else if (escolha == 3) {
                    selecionado = livro3;
                } else {
                    System.out.println("Livro inválido!");
                }

                // Verificando se um livro válido foi selecionado
                if (selecionado != null) {

                    // Registrar empréstimo
                    if (opcao == 2) {

                        System.out.print("Quantidade para empréstimo: ");
                        int qtd = entrada.nextInt();

                        selecionado.emprestar(qtd);

                    // Registrar devolução
                    } else if (opcao == 3) {

                        System.out.print("Quantidade para devolução: ");
                        int qtd = entrada.nextInt();

                        selecionado.devolver(qtd);

                    // Consultar disponibilidade
                    } else {

                        if (selecionado.verificarDisponibilidade()) {
                            System.out.println("Livro disponível!");
                        } else {
                            System.out.println("Livro indisponível!");
                        }
                    }
                }

            // Consultar todos os livros cadastrados
            } else if (opcao == 1) {

                System.out.println("\n===== CONSULTA DE LIVROS =====");

                livro1.exibirInformacoes();
                livro2.exibirInformacoes();
                livro3.exibirInformacoes();

            // Consultar o total de exemplares disponíveis
            } else if (opcao == 5) {

                int total = livro1.quantidade
                        + livro2.quantidade
                        + livro3.quantidade;

                System.out.println("Total de exemplares disponíveis: " + total);

            // Desafio adicional: verificar livros com poucos exemplares
            } else if (opcao == 6) {

                System.out.println("\n===== ALERTA DE ESTOQUE =====");

                livro1.verificarPoucosExemplares();
                livro2.verificarPoucosExemplares();
                livro3.verificarPoucosExemplares();

            // Encerrar o sistema
            } else if (opcao == 0) {

                System.out.println("Sistema encerrado!");

            // Mensagem para opções inválidas
            } else {

                System.out.println("Opção inválida!");

            }

        // O menu continua aparecendo enquanto a opção for diferente de zero
        } while (opcao != 0);

        // Finalizando o Scanner
        entrada.close();
    }
}
