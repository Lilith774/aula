import domain.*;
import application.*;

public class TetrisDDD {
    public static void main(String[] args) {
        Jogador jogador = new Jogador("Thay");
        Jogo jogo = new Jogo(jogador);
        Partida partida = new Partida(jogo);
        partida.iniciar();

        for (int i = 0; i < 22; i++) {
            jogo.moverPecaParaBaixo();
        }

        jogo.pontuarLinhaCompleta();
        jogo.exibirTabuleiro();
        jogo.exibirStatus();
    }
}
