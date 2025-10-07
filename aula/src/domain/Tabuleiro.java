package domain;
import java.util.UUID;

public class Tabuleiro {
    private final UUID id;
    private final int largura;
    private final int altura;
    private final boolean[][] celulasOcupadas;

    public Tabuleiro(int largura, int altura) {
        this.id = UUID.randomUUID();
        this.largura = largura;
        this.altura = altura;
        this.celulasOcupadas = new boolean[altura][largura];
    }

    public boolean posicaoValida(Posicao pos) {
        return pos.getX() >= 0 &&
               pos.getX() < largura &&
               pos.getY() >= 0 &&
               pos.getY() < altura;
    }

    public boolean posicaoOcupada(Posicao pos) {
        if (!posicaoValida(pos)) return false;
        return celulasOcupadas[pos.getY()][pos.getX()];
    }

    public void ocuparPosicao(Posicao pos) {
        if (posicaoValida(pos)) {
            celulasOcupadas[pos.getY()][pos.getX()] = true;
        }
    }

    public void exibirTabuleiro() {
        for (int y = 0; y < altura; y++) {
            for (int x = 0; x < largura; x++) {
                System.out.print(celulasOcupadas[y][x] ? "■ " : "□ ");
            }
            System.out.println();
        }
    }
}
