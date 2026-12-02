package br.edu.ifpb.jogos.exemplos.inimigos.modelo;

import java.util.List;

public class Inimigo {
    public static final int TAMANHO = 44;
    private static final double VELOCIDADE = 155;
    private static final double DISTANCIA_DO_ALVO = 58;
    private double x;
    private double y;

    public Inimigo(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void aproximar(double alvoX, double alvoY, double segundos, List<Inimigo> inimigos) {
        double dx = alvoX - x;
        double dy = alvoY - y;
        double distancia = Math.hypot(dx, dy);
        double caminho = distancia - DISTANCIA_DO_ALVO;
        if (caminho <= 0) {
            return;
        }

        double fracao = Math.min(caminho, VELOCIDADE * segundos) / distancia;
        // Cada tentativa parte da posição mais recente deste inimigo.
        tentarMover(dx * fracao, 0, inimigos);
        tentarMover(0, dy * fracao, inimigos);
    }

    boolean tentarMover(double dx, double dy, List<Inimigo> inimigos) {
        double novoX = x + dx;
        double novoY = y + dy;
        for (Inimigo outro : inimigos) {
            if (outro != this && outro.sobrepoe(novoX, novoY)) {
                return false;
            }
        }
        x = novoX;
        y = novoY;
        return true;
    }

    private boolean sobrepoe(double outroX, double outroY) {
        return x < outroX + TAMANHO && x + TAMANHO > outroX
                && y < outroY + TAMANHO && y + TAMANHO > outroY;
    }

    public double getX() { return x; }
    public double getY() { return y; }
}
