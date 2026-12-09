# Gabarito comentado — Checkpoint 05 — Variante A

[Consulte a prova (PDF)](checkpoint-05-variante-a.pdf).

## Respostas

| Questão | Resposta |
| --- | --- |
| Q1 | B |
| Q2 | A |
| Q3 | C |
| Q4 | E |
| Q5 | C |
| Q6 | A |
| Q7 | D |
| Q8 | B |
| Q9 | D |
| Q10 | E |

Cada questão vale 10 pontos, totalizando 100 pontos. As questões são
independentes e partem do código original do jogo.

## Q1 — Exceção no construtor

**Resposta B.** A sequência é `A`, `C`, `D`, uma mensagem por linha.
`A` é impresso antes do `try`. O construtor recebe velocidade zero e lança
`IllegalArgumentException`. A execução passa diretamente ao `catch`, que imprime
`C`, e depois continua na instrução que imprime `D`.

A impressão de `B` fica depois da construção que falhou e é saltada. O tratamento
da exceção permite que a execução continue após o bloco.

## Q2 — A instância consultada pelo painel

**Resposta A.** `new Jogo()` cria outra partida, com sua própria lista de meteoros,
inicializada vazia. A busca percorre essa lista, não encontra um contato e
devolve `null`. O meteoro visível na janela pertence ao jogo que já estava
em andamento.

A busca termina normalmente. A `NullPointerException` surge na linha 9,
quando o painel tenta executar `m.getX()` com `m` igual a `null`.
Para consultar a partida em andamento, o painel precisa receber sua referência.

## Q3 — Tipo declarado e validade do cast

**Resposta C.** Na tentativa I, a chamada **não compila**. O campo continua declarado
como `Nave`, e esse tipo não oferece `ativarRecargaRapida()`, mesmo quando o
inicializador cria uma `NaveEspecial`.

Na tentativa II, o cast compila, mas lança **`ClassCastException`** em execução.
O inicializador original cria uma `Nave`, e esse objeto não é uma instância de
`NaveEspecial`. O cast não transforma o objeto nem cria uma nave especial.

## Q4 — Último índice e coordenada vertical

**Resposta E.** O trecho correto é:

```java
if (n > 0) mostrar(contatos.get(n - 1).getY());
```

Uma lista com `n` elementos tem índices de `0` a `n - 1`. A condição impede
acesso quando a lista está vazia, e `getY()` consulta a altura do último meteoro.

Usar índice `n` ultrapassa o limite. A condição `n >= 0` aceita a lista vazia,
que levaria ao índice `-1`. `getX()` consulta a posição horizontal, e o índice
`0` seleciona o primeiro elemento, que só coincide com o último numa lista unitária.

## Q5 — Alteração da coleção pelo jogo

**Resposta C.** A solução é criar em `Jogo` uma operação que execute `meteoros.clear()`
e chamá-la pelo painel. O objeto que mantém a coleção passa a oferecer um
comando para a alteração desejada.

`Collections.unmodifiableList` bloqueia operações como `clear()` pela visão
entregue ao painel. Limpar uma cópia não esvazia a lista da partida. Devolver a
lista interna permitiria alterações diretas pelo painel. Ocultar o desenho
mantém os meteoros ativos, e criar outra partida substitui também outros estados.

## Q6 — Recarga entre ciclos

**Resposta A.** É criado **um tiro**, e a recarga termina em **9**.
O disparo define a recarga como 12. No mesmo ciclo, o final de
`Nave.atualizar` já a decrementa.

| Ciclo | Recarga antes de atirar | Tiros criados no ciclo | Recarga ao final |
| --- | --- | --- | --- |
| 10 | 0 | 1 | 11 |
| 11 | 11 | 0 | 10 |
| 12 | 10 | 0 | 9 |

Manter Espaço pressionado mantém `entrada.acao()` verdadeira, mas a condição
`recarga == 0` impede novos disparos nos ciclos 11 e 12.

## Q7 — Disparo sobrescrito

**Resposta D.** Nascem **dois tiros, em 290 e 310**. A nave começa em
`Jogo.LARGURA / 2`, isto é, `600 / 2 = 300`. Sem setas pressionadas, essa
posição permanece igual.

O método herdado `Nave.atualizar` chama `atirar`. Como o objeto é uma
`NaveEspecial`, essa chamada executa a sobrescrita, que usa `getX() - 10`
e `getX() + 10`. O tipo declarado do campo permite chamar `atualizar`,
e o objeto determina a implementação de `atirar` executada nesse percurso.

## Q8 — Colisão e protocolo de remoção

**Resposta B.** Saem **o tiro e o meteoro**, são somados **10 pontos** e as vidas
permanecem iguais. Ao encontrar um meteoro, `Tiro.atualizar` executa
`somarPontos(10)`, remove o meteoro e devolve `true`.

De volta a `Jogo.atualizar`, esse retorno faz o laço remover também o tiro.
Não há chamada a `perderVida()` nesse caminho. Nenhum outro evento de dano
ocorre nas condições fornecidas pela questão.

## Q9 — Última vida e próxima atualização

**Resposta D.** O meteoro é **removido**, restam **0 vidas** e o contador **fica igual
na próxima atualização**. Ao chegar ao fundo, `Meteoro.atualizar` solicita
`perderVida()`, que reduz a última vida a zero e define `fim = true`.

O método do meteoro ainda devolve `true`, e o corpo do laço em `Jogo`
executa a remoção. A condição `!fim` será verificada novamente antes de outra
iteração. Na próxima chamada a `Jogo.atualizar`, a guarda `if (fim) { return; }`
encerra o método antes de `contador++`.

## Q10 — Pausa e retomada

**Resposta E.** O controle deve vir **antes de incrementar o contador**. Primeiro, consulta-se
a tecla para alternar `pausado`. Depois, retorna-se se a pausa estiver ativa.

```java
if (entrada.pausou()) {
    pausado = !pausado;
}
if (pausado) {
    return;
}
// Incremento do contador e atualização dos objetos vêm depois.
```

Essa ordem permite consultar P também durante a pausa e, assim, retomar a
partida. O retorno impede que contador, recarga e posições avancem. A engine
continua chamando `desenhar`, mantendo a partida visível. Verificar a pausa
antes de consultar a tecla impediria a retomada por esse caminho. Verificá-la
após atualizar a nave permitiria alterações antes do congelamento.
