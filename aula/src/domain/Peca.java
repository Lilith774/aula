package domain;

public final class Peca {
    private final String formato;
    private final String cor;
    private final Posicao posicao;

    public Peca(String formato, String cor, Posicao posicao) {
        this.formato = formato;
        this.cor = cor;
        this.posicao = posicao;
    }

    public Peca moverParaBaixo() {
        return new Peca(formato, cor, posicao.moverParaBaixo());
    }

    public String getFormato() { return formato; }
    public String getCor() { return cor; }
    public Posicao getPosicao() { return posicao; }

    @Override
    public String toString() {
        return "Peca{" + formato +
                ", cor=" + cor +
                ", pos=" + posicao + "}";
    }
}
