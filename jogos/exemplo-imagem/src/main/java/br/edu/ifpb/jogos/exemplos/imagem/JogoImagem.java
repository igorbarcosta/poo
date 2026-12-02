package br.edu.ifpb.jogos.exemplos.imagem;

import br.edu.ifpb.jogos.base.Cor;
import br.edu.ifpb.jogos.base.Entrada;
import br.edu.ifpb.jogos.base.Jogo;
import br.edu.ifpb.jogos.base.Tela;

public class JogoImagem implements Jogo {
    private static final int LARGURA_CAJADO = 36;
    private static final int ALTURA_CAJADO = 104;
    private double x = 462;
    private double y = 273;
    private boolean mostrarImagem = true;

    @Override
    public String getTitulo() { return "Exemplo — Imagem PNG"; }

    @Override
    public void atualizar(double segundos, Entrada entrada) {
        if (entrada.reiniciou()) {
            x = 462;
            y = 273;
            mostrarImagem = true;
            return;
        }
        if (entrada.confirmou()) {
            mostrarImagem = !mostrarImagem;
        }
        int horizontal = 0;
        int vertical = 0;
        if (entrada.esquerda()) { horizontal--; }
        if (entrada.direita()) { horizontal++; }
        if (entrada.baixo()) { vertical--; }
        if (entrada.cima()) { vertical++; }
        x = Math.max(0, Math.min(Tela.LARGURA - LARGURA_CAJADO, x + horizontal * 260 * segundos));
        y = Math.max(110, Math.min(600 - ALTURA_CAJADO, y + vertical * 260 * segundos));
    }

    @Override
    public void desenhar(Tela tela) {
        tela.retangulo(0, 0, Tela.LARGURA, Tela.ALTURA, Cor.FUNDO);
        for (int linha = 0; linha < 7; linha++) {
            for (int coluna = 0; coluna < 14; coluna++) {
                Cor cor = (linha + coluna) % 2 == 0 ? Cor.PAINEL : Cor.LINHA;
                tela.retangulo(18 + coluna * 66, 124 + linha * 66, 66, 66, cor);
            }
        }

        if (mostrarImagem) {
            tela.imagem("imagens/cajado.png", x, y, LARGURA_CAJADO, ALTURA_CAJADO);
        } else {
            tela.retangulo(x, y, LARGURA_CAJADO, ALTURA_CAJADO, Cor.CIANO);
        }

        tela.retangulo(0, 600, Tela.LARGURA, 120, Cor.PAINEL);
        tela.retangulo(0, 0, Tela.LARGURA, 110, Cor.PAINEL);
        tela.texto("IMAGEM PNG COM TRANSPARÊNCIA", 40, 680, 1.6, Cor.BRANCO);
        tela.texto(mostrarImagem ? "PNG 36 × 104" : "Retângulo 36 × 104", 40, 640, 1, Cor.CIANO);
        tela.texto("ENTER: alternar visual     SETAS / WASD: mover", 40, 90, 1, Cor.BRANCO);
        tela.texto("R: reiniciar     F11: tela cheia     ESC: sair", 40, 45, 1, Cor.CINZA);
    }
}
