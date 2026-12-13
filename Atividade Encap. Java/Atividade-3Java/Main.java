
public class Main {

    public static void main(String[] args) {

        // Cria um objeto Veiculo
        Veiculo veiculo = new Veiculo("Fiat Uno", "ABC1D23", 120.0);

        // Tenta alugar o veículo duas vezes
        veiculo.alugar();
        veiculo.alugar();

        // Calcula o valor da locação de 5 dias
        double valor = veiculo.calcularLocacao(5);
        System.out.println("Locação de 5 dias: R$ " + valor);

        // Devolve o veículo e tenta devolver novamente
        veiculo.devolver();
        veiculo.devolver();

        // Tenta alterar a diária para -50
        veiculo.setValorDiaria(-50);

        // Altera a diária para 150
        veiculo.setValorDiaria(150);

        // Exibe os dados finais do veículo
        System.out.println("\n--- Dados finais do veículo ---");
        veiculo.exibirInformacoes();
    }
}

