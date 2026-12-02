# Exemplo — Inimigos sem sobreposição

Quatro inimigos perseguem o quadrado ciano. Antes de aceitar cada movimento,
o inimigo verifica se o retângulo na posição proposta invade outro inimigo.

## Execute e observe

1. Abra a raiz `meu-jogo` no VS Code, selecione **Exemplo — Inimigos sem
   sobreposição** e pressione **F5**. Pelo terminal, use
   `.\gradlew.bat inimigos` no Windows ou `./gradlew inimigos` no Linux/macOS.
2. Deixe o jogador parado até os inimigos se aproximarem. Veja onde cada um
   para e como os contornos mostram a separação quando se encostam.
3. Mova o jogador para cima ou para baixo com **setas** ou **WASD**. Alguns
   inimigos conseguem avançar pelo eixo livre quando o outro está ocupado.
4. Pressione **R** para restaurar as posições iniciais ou **Esc** para sair.

## Localize o código

1. `Partida.atualizar` move o jogador e percorre os inimigos em sequência.
2. `Inimigo.aproximar` calcula um deslocamento em direção ao jogador e o
   tenta em dois passos, primeiro no eixo horizontal e depois no vertical.
3. `Inimigo.tentarMover` calcula a posição candidata e a compara com os
   outros retângulos. Só grava a posição se ela estiver livre.

Cada tentativa usa as posições mais recentes, inclusive as dos inimigos
que já se moveram no ciclo. As bordas podem encostar, pois a comparação
exige sobreposição com área positiva. A regra deste exemplo é aplicada
entre inimigos. As interações com o jogador pertencem às regras do seu jogo.

## Adapte ao seu jogo

- Crie os inimigos em posições livres. Ao gerar novos inimigos durante a
  partida, confira a área candidata antes de acrescentar um à lista.
- Se os inimigos têm tamanhos diferentes, use a largura e a altura de cada
  objeto na comparação. Use as coordenadas do modelo para a geometria.
- O exemplo faz deslocamentos curtos em cada atualização. Se um movimento
  puder saltar pelo outro lado de um inimigo, divida-o em passos menores e
  verifique cada passo.

Experimente tentar `x` e `y` de uma só vez e compare quando um eixo está
bloqueado. Os testes conferem o contato de bordas, o bloqueio, o deslizamento
e a separação ao longo de vários ciclos. Execute
`.\gradlew.bat :exemplo-inimigos:test` ou `./gradlew :exemplo-inimigos:test`.
