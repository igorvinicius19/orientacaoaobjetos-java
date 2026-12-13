
public class Main {

    public static void main(String[] args) {

        // Cria um objeto Funcionário
        Funcionario funcionario = new Funcionario(
            "Mariana", "Desenvolvedora", 3000.0, "F001"
        );

        // Aumenta o salário em 10%
        funcionario.aumentarSalario(10);
        System.out.println("Aumentar salário em 10%: R$ " + funcionario.getSalario());

        // Tenta aumentar o salário em -20%
        funcionario.aumentarSalario(-20);

        // Altera o cargo para Analista
        funcionario.setCargo("Analista");
        System.out.println("Alterar cargo para Analista: " + funcionario.getCargo());

        // Tenta alterar o cargo para vazio
        funcionario.setCargo("");

        // Calcula o salário anual
        System.out.println("Salário anual: R$ " + funcionario.calcularSalarioAnual());

        // Exibe os dados finais do funcionário
        System.out.println("\n--- Dados finais ---");
        funcionario.exibirInformacoes();
    }
}
