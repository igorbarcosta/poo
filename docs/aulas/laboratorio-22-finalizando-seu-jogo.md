# Laboratório 22 — Finalizando seu jogo

Imagine que outra pessoa abre seu jogo pela primeira vez. Ela precisa
entender o objetivo, conseguir jogar uma rodada até o fim e começar outra.
Neste laboratório, você vai entregar essa versão do **Projeto 3** e evoluir
uma interação do seu jogo usando interface, herança e exceção.

Esta é uma **prática autônoma de uma semana**. Continue no seu projeto atual
e execute a versão que você tem antes de modificá-la.

!!! info "Uso de IA — Nível 3 — Colaborador"

    A IA pode ajudar a gerar, revisar e investigar o código. Antes de
    incorporar uma mudança, localize onde ela afeta a partida, verifique o
    resultado e confira se você consegue explicar e modificar o trecho.

## Escolha a interação que vai evoluir

Parta de uma interação que já existe ou que falta para completar a rodada.
Pode ser coletar um recurso, acionar um mecanismo ou acertar um alvo.
Escolha uma interação que possa envolver objetos com efeitos distintos.
Se seu jogo já usa uma interface ou uma hierarquia nessa interação,
aproveite a estrutura para integrar uma variação ou reunir uma regra
que hoje está repetida em duas classes.

O exemplo deste roteiro acompanha um jogo de exploração. O jogador precisa
abrir uma passagem e alcançar a saída. No caminho, pode recolher objetos
que recuperam energia ou somam pontos. Em um jogo de defesa, a mesma ideia
pode aparecer em projéteis que atingem alvos diferentes e inimigos que
reagem ou se movem de maneiras próprias.

## Incremento A — Completar a rodada

Defina o objetivo e a condição de término que fazem sentido para seu jogo.
Mostre o que o jogador precisa fazer e os comandos essenciais. Na tela
final, indique o resultado da rodada e como começar outra.

- Faça o modelo registrar o fim da rodada. A apresentação lê esse estado
  e mostra o resultado. Depois do fim, as ações da rodada deixam de alterar
  o resultado.
- Ligue o reinício à restauração dos estados que participam da sua regra.
  Confira, conforme o jogo, posição, placar, vidas, tempo e disponibilidade
  de objetos.
- Se seu jogo já termina, melhore o que a primeira execução revelou. Por
  exemplo, torne o objetivo visível ou complete o reinício de um estado que
  hoje permanece de uma rodada para outra.

No exemplo de exploração, chegar à saída encerra a rodada. Reiniciar
recoloca o jogador no início e restaura a passagem e os objetos coletáveis.

??? tip "Onde encaixar na engine"

    Atualize o estado em `atualizar` e represente-o em `desenhar`. Se você
    usar `entrada.reiniciou()`, confira esse comando antes de retornar por
    fim de rodada. Assim, R ainda funciona na tela de resultado.

??? "Conferir o incremento A"

    Jogue até a condição de término. O resultado aparece e se mantém nos
    ciclos seguintes. Ao reiniciar, a primeira ação da nova rodada produz
    o efeito esperado a partir do estado inicial.

## Incremento B — Usar a mesma operação com objetos diferentes

Agora que a rodada tem um objetivo, ligue a interação escolhida a uma
interface do seu modelo. Defina a operação comum e faça **pelo menos dois
tipos concretos** responderem a ela. Use o tipo da interface no código que
faz a chamada durante a partida. Cada objeto aplica sua regra.

No jogo de exploração, uma porta e um coletável respondem à interação.
Quando o jogador aciona o objeto ao alcance, a porta verifica se pode abrir
e o coletável aplica seu efeito. O código que encaminha a ação faz a mesma
chamada nos dois casos.

??? tip "Um contrato possível"

    ```java
    public interface Interagivel {
        void interagir(Jogador jogador);
    }
    ```

    Adapte o nome, a operação e os parâmetros à sua regra. Depois de
    selecionar o alvo, localize a chamada que encaminha a ação. A
    referência usada nessa chamada pode ter o tipo `Interagivel`.

??? "Conferir o incremento B"

    Provoque uma interação com cada tipo durante a partida. Os objetos
    produzem seus respectivos efeitos. No código, encontre o ponto em que
    a operação é chamada pelo tipo da interface.

## Incremento C — Compartilhar uma regra entre subclasses

Escolha uma família de objetos que participe da rodada. Ao criar ou evoluir
a hierarquia, coloque na classe-base uma regra implementada que os tipos
compartilham. Faça **dois tipos concretos da família** entrarem na partida,
com pelo menos uma subclasse sobrescrevendo um comportamento que o jogador
possa perceber. Os tipos deste incremento podem ser os mesmos do anterior.

Por exemplo, os itens de energia e de pontos são coletáveis. A classe-base
controla a disponibilidade e a coleta única. Cada item aplica seu próprio
efeito quando é recolhido. Ambos ficam indisponíveis depois da coleta e
voltam a aparecer no reinício.

??? tip "Encontre a parte que merece ficar na classe-base"

    Compare dois tipos da sua família. Separe a parte que os dois executam
    da decisão que muda de um tipo para outro. No exemplo, verificar a
    disponibilidade e marcar o item como coletado são passos comuns.
    Recuperar energia ou somar pontos é a variação.

??? "Conferir o incremento C"

    Use os dois tipos em uma rodada. Localize na classe-base a regra que
    ambos executam e, na subclasse, a sobrescrita que explica a diferença
    observada. Depois de reiniciar, confira se a regra volta a valer para
    as novas interações.

## Incremento D — Proteger uma regra com exceção

A rodada já usa objetos com comportamentos diferentes. Escolha uma dessas
regras do modelo e delimite quais argumentos uma operação ou um construtor
aceita. Valide o argumento na classe responsável, antes de alterar o
estado. Para um argumento fora do contrato, lance uma exceção específica
com uma mensagem que indique a restrição.

No exemplo, um item de energia precisa recuperar uma quantidade positiva.
Criá-lo com quantidade zero ou negativa lança `IllegalArgumentException`.
Já tentar recolher um item que foi consumido é uma situação prevista durante
a rodada. A regra de coleta já decide o que acontece nesse caso.

??? tip "Verifique o argumento fora da janela"

    Faça duas chamadas ao modelo, uma com um argumento válido e outra com
    um inválido. Use um teste JUnit com `assertThrows` ou um programa de
    diagnóstico como os da Aula 21. Confira também o estado depois da recusa.
    Se a validação estiver no construtor, verifique que nenhum objeto inválido
    entra na partida.

??? "Conferir o incremento D"

    - Com o argumento válido, a operação produz o efeito previsto.
    - Com o inválido, a exceção esperada é lançada e a mensagem identifica a
      regra violada.
    - Depois da recusa, os objetos existentes e as coleções da partida
      conservam o estado anterior à chamada.

## Verificação final

Abra o jogo e percorra o caminho de quem vai jogar pela primeira vez.
Use os dois comportamentos previstos, chegue ao fim da rodada e reinicie.
Passe novamente pela interação na nova rodada. Confira o caso inválido no
modelo e execute as verificações que seu projeto já possui.

!!! success "Critérios de conclusão"

    - O projeto abre e permite jogar, terminar e reiniciar uma rodada.
    - O jogo mostra o objetivo, os comandos essenciais e o resultado.
    - O mesmo ponto de chamada usa o tipo da interface para acionar cada
      um dos dois tipos concretos durante a partida.
    - Uma regra implementada na classe-base é usada por dois tipos da
      família, e uma sobrescrita produz uma diferença observável.
    - Uma regra do modelo recusa um argumento inválido com exceção
      específica, mensagem clara e preservação de estado.

## Entrega

Prepare a pasta completa do projeto individual, incluindo as alterações
e os arquivos necessários para executar o jogo. Use a conferência acima
para revisar a versão que vai enviar. Consulte as orientações de envio no
[Google Classroom](https://classroom.google.com/c/ODcwOTgzNDMyMjc5).

## Materiais relacionados

- [Laboratório 21 — Objetos que interagem no seu jogo](laboratorio-21-objetos-que-interagem-no-seu-jogo.md) — interação, apresentação e reinício no projeto atual.
- [Aula 17 — Inventário de jogo: interfaces e capacidades](aula-17-inventario-de-jogo-interfaces-e-capacidades.md) — uma mesma capacidade usada com tipos diferentes.
- [Aula 18 — Compartilhando regras sem perder os contratos](aula-18-compartilhando-regras-sem-perder-os-contratos.md) — classe-base, subclasses e variação de comportamento.
- [Aula 21 — Quando uma operação não pode continuar](aula-21-quando-uma-operacao-nao-pode-continuar.md) — contratos, exceções e verificação da recusa.
- [Exemplos para o seu jogo](../materiais/projeto-03/exemplos.md) — portas, salas, imagens PNG e movimento de inimigos, entre outros exemplos.
