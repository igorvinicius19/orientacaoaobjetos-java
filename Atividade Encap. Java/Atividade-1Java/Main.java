
public class Main {

    public static void main(String[] args) {

        // Cria um objeto Aluno
        Aluno aluno = new Aluno("Carlos", "2026001", 18, 8.5);

        // Altera o nome para Pedro
        aluno.setNome("Pedro");
        System.out.println("Alterar nome para Pedro: " + aluno.getNome());

        // Altera a idade para 20
        aluno.setIdade(20);
        System.out.println("Alterar idade para 20: " + aluno.getIdade());

        // Tenta alterar a idade para -5
        aluno.setIdade(-5);

        // Altera a nota para 9
        aluno.setNota(9);
        System.out.println("Alterar nota para 9: " + aluno.getNota());

        // Tenta alterar a nota para 15
        aluno.setNota(15);

        // Tenta alterar o nome para vazio
        aluno.setNome("");

        // Exibe todos os dados finais do aluno
        System.out.println("\n--- Dados finais do aluno ---");
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Matrícula: " + aluno.getMatricula());
        System.out.println("Idade: " + aluno.getIdade());
        System.out.println("Nota: " + aluno.getNota());
    }
}
