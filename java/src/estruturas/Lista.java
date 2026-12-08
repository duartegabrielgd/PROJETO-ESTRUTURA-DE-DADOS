
package estruturas;

public class Lista<T> {

    private class No {
        T dado;
        No proximo;

        No(T dado) {
            this.dado = dado;
            this.proximo = null;
        }
    }

    private No inicio;
    private int tamanho;

    public Lista() {
        inicio = null;
        tamanho = 0;
    }

    public void inserir(T elemento) {
        No novo = new No(elemento);

        if (inicio == null) {
            inicio = novo;
        } else {
            No atual = inicio;

            while (atual.proximo != null) {
                atual = atual.proximo;
            }

            atual.proximo = novo;
        }

        tamanho++;
    }

    public T buscar(T elemento) {
        No atual = inicio;

        while (atual != null) {
            if (atual.dado.equals(elemento)) {
                return atual.dado;
            }

            atual = atual.proximo;
        }

        return null;
    }

    public boolean remover(T elemento) {
        if (inicio == null) {
            return false;
        }

        if (inicio.dado.equals(elemento)) {
            inicio = inicio.proximo;
            tamanho--;
            return true;
        }

        No atual = inicio;

        while (atual.proximo != null) {
            if (atual.proximo.dado.equals(elemento)) {
                atual.proximo = atual.proximo.proximo;
                tamanho--;
                return true;
            }

            atual = atual.proximo;
        }

        return false;
    }

    public void listar() {
        No atual = inicio;

        if (atual == null) {
            System.out.println("Lista vazia.");
            return;
        }

        while (atual != null) {
            System.out.println(atual.dado);
            atual = atual.proximo;
        }
    }

    public int tamanho() {
        return tamanho;
    }

    public boolean estaVazia() {
        return inicio == null;
    }
}
