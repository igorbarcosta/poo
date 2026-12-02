package br.edu.ifpb.jogos.exemplos.inimigos.modelo;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InimigoTest {
    @Test
    void permiteEncostarERecusaPenetrar() {
        Inimigo primeiro = new Inimigo(0, 0);
        Inimigo segundo = new Inimigo(50, 0);
        var inimigos = List.of(primeiro, segundo);

        assertTrue(primeiro.tentarMover(6, 0, inimigos));
        assertEquals(6, primeiro.getX());
        assertFalse(primeiro.tentarMover(1, 0, inimigos));
        assertEquals(6, primeiro.getX());
        assertEquals(0, primeiro.getY());
    }

    @Test
    void avancaNoEixoLivreQuandoOOutroEstaBloqueado() {
        Inimigo primeiro = new Inimigo(0, 0);
        var inimigos = List.of(primeiro, new Inimigo(Inimigo.TAMANHO, 0));

        primeiro.aproximar(120, 120, 1.0 / 30, inimigos);

        assertEquals(0, primeiro.getX());
        assertTrue(primeiro.getY() > 0);
    }

    @Test
    void perseguicaoMantemInimigosSeparadosAoLongoDosCiclos() {
        Partida partida = new Partida();
        var inimigos = partida.getInimigos();
        for (int quadro = 0; quadro < 480; quadro++) {
            int vertical = quadro < 180 ? 0 : quadro < 330 ? 1 : -1;
            partida.atualizar(1.0 / 30, 0, vertical);
            for (int i = 0; i < inimigos.size(); i++) {
                for (int j = i + 1; j < inimigos.size(); j++) {
                    Inimigo a = inimigos.get(i);
                    Inimigo b = inimigos.get(j);
                    assertTrue(a.getX() + Inimigo.TAMANHO <= b.getX()
                                    || b.getX() + Inimigo.TAMANHO <= a.getX()
                                    || a.getY() + Inimigo.TAMANHO <= b.getY()
                                    || b.getY() + Inimigo.TAMANHO <= a.getY(),
                            "Sobreposição no quadro " + quadro + " entre " + i + " e " + j);
                }
            }
        }
    }
}
