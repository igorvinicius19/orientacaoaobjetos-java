


public class Livro {

    // Atributos que armazenam os dados de cada livro
    String titulo;
    String autor;
    int ano;
    int quantidade;

    // Método para exibir as informações do livro
    public void exibirInformacoes() {
        System.out.println("\nLivro: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano: " + ano);
        System.out.println("Disponíveis: " + quantidade);
    }

    // Método para registrar o empréstimo de livros
    public void emprestar(int qtd) {

        // Verifica se a quantidade informada é válida
        if (qtd <= 0) {
            System.out.println("A quantidade deve ser maior que zero!");

        // Verifica se existem exemplares suficientes
        } else if (qtd > quantidade) {
            System.out.println("Exemplares insuficientes!");

        // Atualiza a quantidade após o empréstimo
        } else {
            quantidade -= qtd;
            System.out.println("Empréstimo realizado com sucesso!");
        }
    }

    // Método para registrar a devolução de livros
    public void devolver(int qtd) {

        // Verifica se a quantidade é maior que zero
        if (qtd <= 0) {
            System.out.println("A quantidade deve ser maior que zero!");

        // Adiciona os exemplares devolvidos ao estoque
        } else {
            quantidade += qtd;
            System.out.println("Devolução realizada com sucesso!");
        }
    }

    // Método que verifica se existem livros disponíveis
    public boolean verificarDisponibilidade() {
        return quantidade > 0;
    }

    // Método para verificar se existem poucos exemplares
    public void verificarPoucosExemplares() {

        // Verifica se a quantidade é menor que dois
        if (quantidade < 2) {
            System.out.println("Alerta: " + titulo
                    + " possui poucos exemplares disponíveis!");
        } else {
            System.out.println(titulo + ": quantidade suficiente.");
        }
    }
}
