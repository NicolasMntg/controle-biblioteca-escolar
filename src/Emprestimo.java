public class Emprestimo {

    Aluno aluno;
    Livro livro;
    boolean devolvido;

    void realizarEmprestimo() {

        if (livro.quantidadeDisponivel <= 0) {
            throw new RuntimeException("Livro indisponível");
        }

        livro.quantidadeDisponivel--;
        devolvido = false;
    }

    void registrarDevolucao() {

        if (devolvido) {
            throw new RuntimeException("Livro já foi devolvido");
        }

        livro.quantidadeDisponivel++;
        devolvido = true;
    }
}