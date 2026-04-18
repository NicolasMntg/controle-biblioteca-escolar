# Sistema de Controle de Biblioteca Escolar


Sistema desenvolvido para gerenciar empréstimos de livros em uma biblioteca escolar, permitindo controle de disponibilidade e devoluções.

---

## Tabelas Identificadas

### Livro

* id
* titulo
* autor
* quantidadeDisponivel

### Aluno

* id
* nome

### Emprestimo

* id
* id_aluno
* id_livro
* data_emprestimo
* data_devolucao

---

## Regras de Negócio

* Não permitir livro com título vazio
* Não permitir quantidade negativa
* Não permitir empréstimo sem disponibilidade
* Deve ser possível registrar devolução
* Deve ser possível consultar livros emprestados
* Deve ser possível consultar alunos com empréstimos ativos

---

## Estrutura

* Branch **sem-mvc** → implementação simples
* Branch **com-mvc** → arquitetura em camadas (MVC)
