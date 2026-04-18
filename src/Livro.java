public class Livro {
    String titulo;
    String autor;
    int quantidadeDisponivel;

    void validar() {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new RuntimeException("Título do livro não pode ser vazio");
        }

        if (quantidadeDisponivel < 0) {
            throw new RuntimeException("Quantidade não pode ser negativa");
        }
    }
}