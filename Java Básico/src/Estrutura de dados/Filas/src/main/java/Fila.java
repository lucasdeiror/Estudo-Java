public class Fila<T> {

    private No<T> inicio;
    private No<T> fim;
    private int quantidade;

    public Fila() {
        inicio = null;
        fim = null;
        quantidade = 0;
    }

    public void Inserir(T elemento) {
        No<T> nova = new No<>(elemento);

        if (isEmpty()) {
            inicio = nova;
            fim = nova;
        } else {
            fim.setProximo(nova);
            fim = nova;
        }

        quantidade++;
    }

    public boolean existeDado(T elemento) {
        if (isEmpty()) {
            return false;
        }

        return inicio.getElemento().equals(elemento);
    }

    public boolean isEmpty() {
        return inicio == null;
    }

    public T Recuperar() {
        if (isEmpty()) {
            throw new IllegalStateException("A fila está vazia.");
        }

        return inicio.getElemento();
    }

    public void Alterar(T elemento) {
        if (isEmpty()) {
            throw new IllegalStateException("A fila está vazia.");
        }

        inicio.setElemento(elemento);
    }

    public void Remover() {
        if (isEmpty()) {
            throw new IllegalStateException("A fila está vazia.");
        }

        No<T> aux = inicio;
        aux = inicio.getProximo();
        inicio.setProximo(null);
        inicio = aux;

        quantidade--;

        if (quantidade == 0) {
            fim = null;
        }
    }

    public int tamanho() {
        return quantidade;
    }

    public void limpa() {
        inicio = null;
        fim = null;
        quantidade = 0;
    }
}
