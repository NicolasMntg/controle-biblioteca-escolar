public class Main {
    public static void main(String[] args) {

        // Criando livro
        Livro livro = new Livro();
        livro.titulo = "Java Básico";
        livro.autor = "Autor X";
        livro.quantidadeDisponivel = 2;
        // Validando Livro
        livro.validar();

        // Criando aluno
        Aluno aluno = new Aluno();
        aluno.nome = "Carlos";

        // Criando empréstimo
        Emprestimo emp = new Emprestimo();
        emp.aluno = aluno;
        emp.livro = livro;

        // Realizando empréstimo
        emp.realizarEmprestimo();

        System.out.println("Livro restante: " + livro.quantidadeDisponivel);

        // Devolução
        emp.registrarDevolucao();

        System.out.println("Livro após devolução: " + livro.quantidadeDisponivel);
    }
}