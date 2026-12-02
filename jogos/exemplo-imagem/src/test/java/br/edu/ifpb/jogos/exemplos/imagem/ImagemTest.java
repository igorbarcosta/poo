package br.edu.ifpb.jogos.exemplos.imagem;

import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ImagemTest {
    @Test
    void cajadoEmpacotadoTemTransparenciaEArteVisivel() throws IOException {
        try (var recurso = JogoImagem.class.getResourceAsStream("/imagens/cajado.png")) {
            assertNotNull(recurso);
            var imagem = ImageIO.read(recurso);
            assertEquals(36, imagem.getWidth());
            assertEquals(104, imagem.getHeight());
            assertTrue(imagem.getColorModel().hasAlpha());
            assertEquals(0, imagem.getRGB(0, 0) >>> 24);
            assertEquals(255, imagem.getRGB(18, 85) >>> 24);
        }
    }
}
