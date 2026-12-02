package br.edu.ifpb.jogos.exemplos.inimigos.modelo;

import java.util.List;

public class Partida {
    public static final int TAMANHO_JOGADOR = 36;
    private double jogadorX = 200;
    private double jogadorY = 335;
    private final List<Inimigo> inimigos = List.of(
            new Inimigo(400, 365), new Inimigo(500, 290),
            new Inimigo(605, 365), new Inimigo(705, 290));

    public void atualizar(double segundos, int horizontal, int vertical) {
        jogadorX = Math.max(0, Math.min(960 - TAMANHO_JOGADOR, jogadorX + horizontal * 250 * segundos));
        jogadorY = Math.max(110, Math.min(600 - TAMANHO_JOGADOR, jogadorY + vertical * 250 * segundos));
        double ajusteCentro = (TAMANHO_JOGADOR - Inimigo.TAMANHO) / 2.0;
        for (Inimigo inimigo : inimigos) {
            inimigo.aproximar(jogadorX + ajusteCentro, jogadorY + ajusteCentro, segundos, inimigos);
        }
    }

    public double getJogadorX() { return jogadorX; }
    public double getJogadorY() { return jogadorY; }
    public List<Inimigo> getInimigos() { return inimigos; }
}
