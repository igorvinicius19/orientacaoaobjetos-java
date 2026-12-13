
public class Funcionario {

    // Atributos privados
    private String nome;
    private String cargo;
    private double salario;
    private String matricula;

    // Construtor da classe
    public Funcionario(String nome, String cargo, double salario, String matricula) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.matricula = matricula;
    }

    // Getters para acessar os atributos
    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }

    public double getSalario() {
        return salario;
    }

    public String getMatricula() {
        return matricula;
    }

    // Setter para alterar o nome
    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("Nome inválido!");
        }
    }

    // Setter para alterar o cargo
    public void setCargo(String cargo) {
        if (cargo != null && !cargo.trim().isEmpty()) {
            this.cargo = cargo;
        } else {
            System.out.println("Cargo inválido!");
        }
    }

    // Método para aumentar o salário
    public void aumentarSalario(double percentual) {

        if (percentual > 0) {
            salario = salario + (salario * percentual / 100);
        } else {
            System.out.println("Aumento de salário negado!");
        }
    }

    // Método para calcular o salário anual
    public double calcularSalarioAnual() {
        return salario * 12;
    }

    // Método para exibir as informações do funcionário
    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: R$ " + salario);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Salário anual: R$ " + calcularSalarioAnual());
    }
}
