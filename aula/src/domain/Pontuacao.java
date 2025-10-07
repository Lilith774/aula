package domain;

public final class Pontuacao {
    private final int valor;

    public Pontuacao(int valor) {
        this.valor = valor;
    }

    public Pontuacao adicionarPontos(int pontos) {
        return new Pontuacao(this.valor + pontos);
    }

    public int getValor() { return valor; }

    @Override
    public String toString() {
        return valor + " pontos";
    }
}
