
public class Veiculo {

    // Atributos privados
    private String modelo;
    private String placa;
    private double valorDiaria;
    private boolean disponivel;

    // Construtor da classe
    public Veiculo(String modelo, String placa, double valorDiaria) {
        this.modelo = modelo;
        this.placa = placa;
        this.disponivel = true;

        // Define o valor da diária
        setValorDiaria(valorDiaria);
    }

    // Getters para acessar os atributos
    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    // Setter para alterar o valor da diária
    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria > 0) {
            this.valorDiaria = valorDiaria;
            System.out.println("Valor da diária alterado!");
        } else {
            System.out.println("Valor da diária inválido!");
        }
    }

    // Método para alugar o veículo
    public void alugar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Aluguel permitido!");
        } else {
            System.out.println("Aluguel negado! Veículo indisponível.");
        }
    }

    // Método para devolver o veículo
    public void devolver() {
        if (!disponivel) {
            disponivel = true;
            System.out.println("Devolução permitida!");
        } else {
            System.out.println("Devolução negada! Veículo já está disponível.");
        }
    }

    // Método para calcular o valor da locação
    public double calcularLocacao(int dias) {
        if (dias > 0) {
            return valorDiaria * dias;
        } else {
            System.out.println("Quantidade de dias inválida!");
            return 0;
        }
    }

    // Método para exibir as informações do veículo
    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Placa: " + placa);
        System.out.println("Valor da diária: R$ " + valorDiaria);
        System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
    }
}
