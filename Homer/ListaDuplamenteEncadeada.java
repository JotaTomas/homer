public class ListaDuplamenteEncadeada {
    No inicio;
    No fim;
    int tamanho;

    public ListaDuplamenteEncadeada() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    public void inserirFim(String valor) {
        No novo = new No(valor);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
        tamanho++;
    }

    public void inserirInicio(String valor) {
        No novo = new No(valor);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
        tamanho++;
    }

    public void inserirPosicao(String valor, int posicao) {
        if (posicao <= 0) {
            inserirInicio(valor);
            return;
        }
        if (posicao >= tamanho) {
            inserirFim(valor);
            return;
        }
        No novo = new No(valor);
        No atual = inicio;
        for (int i = 0; i < posicao - 1; i++) atual = atual.proximo;
        novo.proximo = atual.proximo;
        novo.anterior = atual;
        atual.proximo.anterior = novo;
        atual.proximo = novo;
        tamanho++;
    }

    public boolean contem(String valor) {
        No atual = inicio;
        while (atual != null) {
            if (atual.valor.equalsIgnoreCase(valor)) return true;
            atual = atual.proximo;
        }
        return false;
    }

    public void removerInicio() {
        if (inicio == null) return;
        if (inicio == fim) {
            inicio = fim = null;
        } else {
            inicio = inicio.proximo;
            inicio.anterior = null;
        }
        tamanho--;
    }

    public void removerFim() {
        if (fim == null) return;
        if (inicio == fim) {
            inicio = fim = null;
        } else {
            fim = fim.anterior;
            fim.proximo = null;
        }
        tamanho--;
    }

    public void removerPosicao(int posicao) {
        if (posicao < 0 || posicao >= tamanho) return;
        if (posicao == 0) {
            removerInicio();
            return;
        }
        if (posicao == tamanho - 1) {
            removerFim();
            return;
        }
        No atual = inicio;
        for (int i = 0; i < posicao; i++) atual = atual.proximo;
        atual.anterior.proximo = atual.proximo;
        atual.proximo.anterior = atual.anterior;
        tamanho--;
    }

    public void limpar() {
        inicio = fim = null;
        tamanho = 0;
    }

    public void imprimir() {
        No atual = inicio;
        System.out.print("[");
        while (atual != null) {
            System.out.print(atual.valor);
            if (atual.proximo != null) System.out.print(" ⇄ ");
            atual = atual.proximo;
        }
        System.out.println("]");
    }

    public int tamanho() {
        return tamanho;
    }
}