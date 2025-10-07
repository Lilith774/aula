package application;
import domain.*;
import java.util.*;

public class Partida {
    private final UUID id;
    private final Jogo jogo;
    private final Date dataInicio;

    public Partida(Jogo jogo) {
        this.id = UUID.randomUUID();
        this.jogo = jogo;
        this.dataInicio = new Date();
    }

    public void iniciar() {
        System.out.println("Partida iniciada em " + dataInicio);
        jogo.exibirStatus();
    }
}
