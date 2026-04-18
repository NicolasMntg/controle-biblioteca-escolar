import model.*;
import controller.EmprestimoController;

public class Main {
    public static void main(String[] args) {

        // Criando livro
        Livro livro = new Livro();
        livro.setTitulo("Java Básico");
        livro.setAutor("Autor X");
        livro.setQuantidadeDisponivel(1);
        // Testando erro Livro Indisponivel
        // livro.setQuantidadeDisponivel(0);

        // Criando aluno
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos");

        // Criando empréstimo
        Emprestimo emp = new Emprestimo();
        emp.setAluno(aluno);
        emp.setLivro(livro);

        // Controller
        EmprestimoController controller = new EmprestimoController();

        // Realizando empréstimo
        controller.emprestar(emp);

        System.out.println("Quantidade após empréstimo: " + livro.getQuantidadeDisponivel());

        // Testando erro - Emprestar livro sem estoque
        //controller.emprestar(emp);

        // Devolução
        controller.devolver(emp);

        // Testando erro - Devolver livro duas vezes
        //controller.devolver(emp);

        System.out.println("Quantidade após devolução: " + livro.getQuantidadeDisponivel());
    }
}