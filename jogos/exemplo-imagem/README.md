# Exemplo — Imagem PNG

O mesmo objeto aparece como um cajado em PNG transparente ou um retângulo
ciano. As duas formas de desenhar usam a mesma posição e as mesmas dimensões.

## Execute e observe

1. Abra a raiz `meu-jogo` no VS Code, selecione **Exemplo — Imagem PNG** e
   pressione **F5**. Pelo terminal, use `.\gradlew.bat imagem` no Windows ou
   `./gradlew imagem` no Linux/macOS.
2. Passe o cajado pelas duas cores do fundo com **setas** ou **WASD**.
   Observe o quadriculado nos recortes da imagem e o brilho branco da esfera.
3. Pressione **Enter**. O retângulo mostra a área de desenho de 36 × 104.
   Mova-o e pressione **Enter** novamente para ver o PNG na nova posição.
4. Pressione **R** para voltar ao estado inicial ou **Esc** para sair.

## Localize o código

`JogoImagem.atualizar` move a posição e troca a forma de representação.
`JogoImagem.desenhar` escolhe o que aparece naquela área. O PNG fornecido
para esta demonstração está em `src/main/resources/imagens/cajado.png`.

A chamada recebe o caminho relativo a `src/main/resources`, as coordenadas
do canto inferior esquerdo, a largura e a altura desejadas na tela.

```java
tela.imagem("imagens/cajado.png", x, y, 36, 104);
```

O adaptador da engine carrega a textura no primeiro uso e a reutiliza nos
quadros seguintes. A transparência vem dos pixels do PNG.

## Adapte ao seu jogo

Salve o seu PNG em `src/main/resources/imagens` do seu jogo. No método de
desenho, passe para `tela.imagem` a posição do participante e as dimensões
visuais. Conserve as responsabilidades do modelo por movimento e colisões.

Se a sua cópia anterior da engine ainda não tem `imagem`, incorpore os dois
arquivos correspondentes da engine atual à sua cópia do projeto, ajustando
qualquer personalização local que já tenha feito nesses arquivos.

- `engine/src/main/java/br/edu/ifpb/jogos/base/Tela.java`
- `engine/src/main/java/br/edu/ifpb/jogos/desktop/TelaLibGdx.java`

Altere as duas dimensões na mesma proporção e confirme com **Enter** que
a imagem e o retângulo continuam usando a mesma área. O teste de recursos
confere o PNG empacotado, seu tamanho e o canal de transparência.
