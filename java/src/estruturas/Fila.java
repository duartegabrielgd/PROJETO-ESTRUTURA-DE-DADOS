
package estruturas;

public class Fila<T> {

    private class No {
        T dado;
        No proximo;

        No(T dado) {
            this.dado = dado;
            this.proximo = null;
        }
    }

    private No inicio;
    private No fim;
    private int tamanho;

    public Fila() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    // Adiciona no final da fila
    public void enfileirar(T elemento) {
        No novo = new No(elemento);

        if (fim == null) {
            inicio = novo;
        } else {
            fim.proximo = novo;
        }

        fim = novo;
        tamanho++;
    }

    // Remove o primeiro da fila
    public T desenfileirar() {
        if (estaVazia()) {
            return null;
        }

        T elemento = inicio.dado;
        inicio = inicio.proximo;

        if (inicio == null) {
            fim = null;
        }

        tamanho--;
        return elemento;
    }

    // Consulta o primeiro da fila
    public T consultarInicio() {
        if (estaVazia()) {
            return null;
        }

        return inicio.dado;
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int tamanho() {
        return tamanho;
    }

    public void listar() {
        No atual = inicio;

        while (atual != null) {
            System.out.println(atual.dado);
            atual = atual.proximo;
        }
    }
}
