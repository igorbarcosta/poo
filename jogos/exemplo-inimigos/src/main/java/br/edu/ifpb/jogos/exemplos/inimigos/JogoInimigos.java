package br.edu.ifpb.jogos.exemplos.inimigos;

import br.edu.ifpb.jogos.base.Cor;
import br.edu.ifpb.jogos.base.Entrada;
import br.edu.ifpb.jogos.base.Jogo;
import br.edu.ifpb.jogos.base.Tela;
import br.edu.ifpb.jogos.exemplos.inimigos.modelo.Inimigo;
import br.edu.ifpb.jogos.exemplos.inimigos.modelo.Partida;

public class JogoInimigos implements Jogo {
    private Partida partida = new Partida();

    @Override
    public String getTitulo() { return "Exemplo — Inimigos sem sobreposição"; }

    @Override
    public void atualizar(double segundos, Entrada entrada) {
        if (entrada.reiniciou()) {
            partida = new Partida();
            return;
        }
        int horizontal = 0;
        int vertical = 0;
        if (entrada.esquerda()) { horizontal--; }
        if (entrada.direita()) { horizontal++; }
        if (entrada.baixo()) { vertical--; }
        if (entrada.cima()) { vertical++; }
        partida.atualizar(segundos, horizontal, vertical);
    }

    @Override
    public void desenhar(Tela tela) {
        tela.retangulo(0, 0, Tela.LARGURA, Tela.ALTURA, Cor.FUNDO);
        tela.retangulo(0, 350, Tela.LARGURA, 2, Cor.LINHA);
        int numero = 1;
        for (Inimigo inimigo : partida.getInimigos()) {
            double x = inimigo.getX();
            double y = inimigo.getY();
            tela.retangulo(x, y, Inimigo.TAMANHO, Inimigo.TAMANHO, Cor.LINHA);
            tela.retangulo(x + 2, y + 2, Inimigo.TAMANHO - 4, Inimigo.TAMANHO - 4, Cor.LARANJA);
            tela.texto(Integer.toString(numero++), x + 16, y + 29, 0.8, Cor.FUNDO);
        }
        tela.retangulo(partida.getJogadorX(), partida.getJogadorY(),
                Partida.TAMANHO_JOGADOR, Partida.TAMANHO_JOGADOR, Cor.CIANO);
        tela.retangulo(0, 600, Tela.LARGURA, 120, Cor.PAINEL);
        tela.retangulo(0, 0, Tela.LARGURA, 110, Cor.PAINEL);
        tela.texto("INIMIGOS SEM SOBREPOSIÇÃO", 40, 680, 1.6, Cor.BRANCO);
        tela.texto("Quatro inimigos perseguem o jogador, um movimento por vez.", 40, 640, 1, Cor.CIANO);
        tela.texto("Espere a aproximação e depois mova o jogador para cima ou para baixo.",
                40, 90, 1, Cor.BRANCO);
        tela.texto("SETAS / WASD: mover     R: reiniciar     F11: tela cheia     ESC: sair",
                40, 45, 1, Cor.CINZA);
    }
}
