package domain;
import java.util.UUID;

public class Jogo {
    private final UUID id;
    private final Jogador jogador;
    private final Tabuleiro tabuleiro;
    private Pontuacao pontuacaoAtual;
    private Peca pecaAtual;

    public Jogo(Jogador jogador) {
        this.id = UUID.randomUUID();
        this.jogador = jogador;
        this.tabuleiro = new Tabuleiro(10, 20);
        this.pontuacaoAtual = new Pontuacao(0);
        this.pecaAtual = new Peca("Quadrado", "Azul", new Posicao(5, 0));
    }

    public void moverPecaParaBaixo() {
        Peca novaPeca = pecaAtual.moverParaBaixo();
        if (tabuleiro.posicaoValida(novaPeca.getPosicao())) {
            pecaAtual = novaPeca;
            System.out.println("Peça movida: " + pecaAtual);
        } else {
            System.out.println("Movimento inválido!");
            fixarPeca();
        }
    }

    private void fixarPeca() {
        tabuleiro.ocuparPosicao(pecaAtual.getPosicao());
        System.out.println("Peça fixada no tabuleiro");
    }

    public void pontuarLinhaCompleta() {
        pontuacaoAtual = pontuacaoAtual.adicionarPontos(100);
        System.out.println("Linha completa! " + pontuacaoAtual);
    }

    public void exibirStatus() {
        System.out.println("Jogador: " + jogador.getNome());
        System.out.println("Pontuação: " + pontuacaoAtual);
        System.out.println("Peça atual: " + pecaAtual);
    }

    public void exibirTabuleiro() {
        tabuleiro.exibirTabuleiro();
    }
}
