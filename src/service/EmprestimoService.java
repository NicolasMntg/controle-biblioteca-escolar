package service;

import model.*;

public class EmprestimoService {

    public void realizarEmprestimo(Emprestimo emp) {

        Livro livro = emp.getLivro();

        // validar título
        if (livro.getTitulo() == null || livro.getTitulo().trim().isEmpty()) {
            throw new RuntimeException("Título do livro não pode ser vazio");
        }

        // validar quantidade
        if (livro.getQuantidadeDisponivel() < 0) {
            throw new RuntimeException("Quantidade inválida");
        }

        // verificar disponibilidade
        if (livro.getQuantidadeDisponivel() <= 0) {
            throw new RuntimeException("Livro indisponível");
        }

        // realizar empréstimo
        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() - 1);
        emp.setDevolvido(false);
    }

    public void registrarDevolucao(Emprestimo emp) {

        if (emp.isDevolvido()) {
            throw new RuntimeException("Livro já foi devolvido");
        }

        Livro livro = emp.getLivro();

        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() + 1);
        emp.setDevolvido(true);
    }
}