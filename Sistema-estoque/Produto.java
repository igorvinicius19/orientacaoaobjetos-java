

public class Produto {

    // Atributos que armazenam os dados do produto
    String nome;
    double preco;
    int quantidade;

    // Método para exibir as informações do produto
    public void exibirInformacoes() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço unitário: R$ " + preco);
        System.out.println("Quantidade atual: " + quantidade);
    }

    // Método para adicionar produtos ao estoque
    public void adicionarEstoque(int qtd) {

        // Verifica se a quantidade informada é maior que zero
        if (qtd > 0) {
            quantidade = quantidade + qtd;
            System.out.println("Entrada realizada com sucesso!");
        } else {
            System.out.println("A quantidade deve ser maior que zero!");
        }
    }

    // Método para retirar produtos do estoque
    public void retirarEstoque(int qtd) {

        // Verifica se a quantidade é válida
        if (qtd <= 0) {
            System.out.println("A quantidade deve ser maior que zero!");

        // Verifica se existe estoque suficiente
        } else if (qtd > quantidade) {
            System.out.println("Estoque insuficiente!");

        // Atualiza a quantidade após a retirada
        } else {
            quantidade = quantidade - qtd;
            System.out.println("Saída realizada com sucesso!");
        }
    }

    // Método para calcular o valor total do estoque
    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    // Método para simular o desconto no preço do produto
    public double calcularDesconto(double percentual) {
        double novoPreco = preco - (preco * percentual / 100);
        return novoPreco;
    }
}
