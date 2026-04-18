import model.*;
import controller.EmprestimoController;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Emprestimo> emprestimos = new ArrayList<>();

        // Criando livro
        Livro livro = new Livro();
        livro.setTitulo("Java Básico");
        livro.setAutor("Autor X");
        livro.setQuantidadeDisponivel(3);
        // Testando erro Livro Indisponivel
        // livro.setQuantidadeDisponivel(0);

        // Criando aluno
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos");

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Nicolas");

        // Criando empréstimo
        Emprestimo emp = new Emprestimo();
        emp.setAluno(aluno);
        emp.setLivro(livro);

        Emprestimo emp2 = new Emprestimo();
        emp2.setAluno(aluno2);
        emp2.setLivro(livro);

        // Controller
        EmprestimoController controller = new EmprestimoController();

        // Realizando empréstimo
        controller.emprestar(emp);
        emprestimos.add(emp);

        controller.emprestar(emp2);
        emprestimos.add(emp2);

        System.out.println("Quantidade após empréstimo: " + livro.getQuantidadeDisponivel());

        // Testando erro - Emprestar livro sem estoque
        //controller.emprestar(emp);

        // Devolução
        controller.devolver(emp);

        // Testando erro - Devolver livro duas vezes
        //controller.devolver(emp);

        System.out.println("Quantidade após devolução: " + livro.getQuantidadeDisponivel());
        System.out.println("\n--------------- Alunos com livros em aberto ---------------");

        for (Emprestimo e : emprestimos) {
            if (!e.isDevolvido()) {
                System.out.println(e.getAluno().getNome());
            }
        }

        System.out.println("\n--------------- Livros Emprestados ---------------");

        for (Emprestimo e : emprestimos) {
            if (!e.isDevolvido()) {
                System.out.println(e.getLivro().getTitulo());
            }
        }
    }
}