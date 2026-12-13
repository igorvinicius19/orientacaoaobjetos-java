
public class Aluno {

    // Atributos privados
    private String nome;
    private String matricula;
    private int idade;
    private double nota;

    // Construtor da classe
    public Aluno(String nome, String matricula, int idade, double nota) {
        this.nome = nome;
        this.matricula = matricula;
        setIdade(idade);
        setNota(nota);
    }

    // Getters para acessar os atributos
    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getIdade() {
        return idade;
    }

    public double getNota() {
        return nota;
    }

    // Setter para alterar o nome
    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("Nome inválido!");
        }
    }

    // Setter para alterar a idade
    public void setIdade(int idade) {
        if (idade > 0) {
            this.idade = idade;
        } else {
            System.out.println("Idade inválida!");
        }
    }

    // Setter para alterar a nota
    public void setNota(double nota) {
        if (nota >= 0 && nota <= 10) {
            this.nota = nota;
        } else {
            System.out.println("Nota inválida!");
        }
    }
}
