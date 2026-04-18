package controller;

import model.Emprestimo;
import service.EmprestimoService;

public class EmprestimoController {

    EmprestimoService service = new EmprestimoService();

    public void emprestar(Emprestimo emp) {
        service.realizarEmprestimo(emp);
    }

    public void devolver(Emprestimo emp) {
        service.registrarDevolucao(emp);
    }
}