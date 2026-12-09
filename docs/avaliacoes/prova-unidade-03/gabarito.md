# Gabarito comentado — Prova da Unidade 03

[Consulte a prova (PDF)](prova-unidade-03.pdf).

## Respostas

| Questão | Resposta |
| --- | --- |
| Q1 | `1` |
| Q2 | C |
| Q3 | A |
| Q4 | B |
| Q5 | D |
| Q6 | A |
| Q7 | `5` |
| Q8 | E |
| Q9 | `7` |
| Q10 | C |
| Q11 | B |
| Q12 | `LOCAL SAIDA CLIENTE FIM` |
| Q13 | `2` |
| Q14 | A |
| Q15 | D |
| Q16 | `-2` |
| Q17 | E |
| Q18 | C |
| Q19 | C |
| Q20 | B |

Cada questão vale 5 pontos, totalizando 100 pontos. A numeração segue o PDF
disponível nesta página. As questões são independentes, e as alterações
apresentadas em cada uma valem somente para ela.

## Q1 — Referências e reatribuição

**Resposta `1`.** `principal` e `apoio` começam referenciando o mesmo jogador, com energia 4.
`apoio.gastar(3)` altera esse objeto, deixando sua energia em 1.

A atribuição `apoio = new Jogador(8)` faz apenas `apoio` alcançar outro jogador.
A recuperação seguinte altera esse segundo objeto, cuja energia passa a 9.
`principal` continua alcançando o primeiro, portanto sua consulta imprime `1`.

## Q2 — Dois jogadores independentes

**Resposta C.** A alternativa C executa `new Jogador(5)` em cada passagem do laço e guarda
cada referência no índice correspondente. As duas posições ficam preenchidas
com instâncias distintas, ambas com energia 5.

Em A, as duas posições alcançam o mesmo objeto. Em B, o array contém referências
`null`, e a chamada a `recuperar` falha. D cria objetos distintos, mas o segundo
começa com energia 6. E escreve duas vezes na posição 0 e deixa a posição 1 vazia.

## Q3 — Campo e parâmetro no construtor

**Resposta A.** A expressão retorna **0**. Na atribuição `energia = energia`, os dois nomes
resolvem para o parâmetro do construtor. A instrução atribui o parâmetro a ele
mesmo, e o campo de instância mantém o valor inicial padrão de um `int`, zero.

O argumento 6 passa pela validação. O getter apenas devolve o campo do objeto
criado. A forma `this.energia = energia` identifica explicitamente o campo que
deveria receber o valor do parâmetro.

## Q4 — Estado estático e estado de instância

**Resposta B.** Os valores são **1 e 3**, respectivamente. Cada contador possui seu próprio
campo `local`. Apenas uma chamada é feita a `a.marcar()`, deixando
`a.getLocal()` igual a 1. As outras duas chamadas alteram o campo local de `b`.

O campo `total` é `static` e pertence à classe. As três chamadas o incrementam,
independentemente do contador que as recebe, levando o total a 3.

## Q5 — Visão da lista e objetos consultados

**Resposta D.** A visão devolvida por `Collections.unmodifiableList` impede operações
estruturais por ela, como adicionar e remover elementos. Seus elementos
continuam sendo referências aos objetos mantidos pela sala.

O índice 0 contém uma bateria. A chamada a `interagir` alcança essa mesma
bateria, recupera a energia do jogador de 4 para 7 e marca o coletável como
indisponível. A visão não copia os objetos nem torna seus campos constantes.

## Q6 — Responsabilidades e validação

**Resposta A.** `Sala.gastarEnergia` deve verificar `aberta` antes de solicitar o gasto,
pois a sala mantém esse estado e coordena a operação. `Jogador.gastar` deve
validar a quantidade, garantindo a regra também nas chamadas diretas ao jogador.

Concentrar as verificações nas telas deixa outros chamadores sem proteção.
Retirar a validação do jogador permite quantidades inválidas nas chamadas que
não passam pela sala. Copiar `aberta` para o jogador introduz outro estado a
sincronizar para uma regra que pertence à sala.

## Q7 — Despacho até o efeito da bateria

**Resposta `5`.** A chamada `objeto.interagir(jogador)` executa o método herdado de
`Coletavel`. Como o coletável está disponível, esse método chama `aplicar`.
O objeto é uma `BateriaGasta`, portanto executa sua sobrescrita, que solicita
`jogador.recuperar(1)`.

A energia passa de 4 para 5. O `super(4)` inicializa a quantidade mantida por
`Bateria`, mas a sobrescrita não chama `super.aplicar`. Por isso, a quantidade
4 guardada na base não determina a recuperação realizada nesse trecho.

## Q8 — Operações oferecidas pela interface

**Resposta E.** O trecho não compila. O tipo declarado de `objeto` é `Interagivel`, que
oferece apenas `interagir(Jogador)`. A chamada a `estaDisponivel()` não está
disponível por esse tipo.

A instância de `Bateria` possui o método herdado de `Coletavel`, mas a verificação
da chamada usa o tipo declarado da referência. O despacho dinâmico escolhe a
implementação de uma chamada aceita pelo compilador.

## Q9 — Sobrescrita com chamada à superclasse

**Resposta `7`.** `interagir` chega à sobrescrita de `aplicar` em `MoedaBonus`.
Primeiro, `super.aplicar(jogador)` executa o efeito de `Moeda`, somando o valor
5 recebido pelo construtor. Depois, `ganharPontos(2)` acrescenta mais 2.

Como o jogador começa com zero pontos, a consulta imprime `0 + 5 + 2 = 7`.
A chamada a `super` executa o corpo da superclasse sobre o mesmo objeto.

## Q10 — Restrição do parâmetro de adicionar

**Resposta C.** O método proposto compila porque `Coletavel` implementa `Interagivel`,
e a lista de `Interagivel` pode receber seus objetos. Baterias e moedas
continuam aceitas por serem subclasses de `Coletavel`.

`Porta` implementa `Interagivel`, mas não pertence à hierarquia de `Coletavel`.
Ela deixa de ser um argumento aceito pelo método proposto. Guardá-la antes
numa variável `Interagivel` não satisfaz o parâmetro mais restrito. As interações
aceitas continuam usando despacho dinâmico.

## Q11 — Outra sala com jogador compartilhado

**Resposta B.** O construtor de `Painel` executa `new Sala(...)`, criando outra sala.
O argumento `recebida.getJogador()` é a referência ao jogador já mantido pela
sala original, portanto as duas salas compartilham esse jogador.

Cada construção de `Sala` cria uma lista própria, uma bateria e uma moeda.
Assim, o painel guarda outra sala, com o mesmo jogador e novos coletáveis.
Interagir com um coletável de uma sala não consome o coletável da outra,
embora ambas as salas possam alterar o jogador compartilhado.

## Q12 — Relançamento, finally e tratamento externo

**Resposta `LOCAL SAIDA CLIENTE FIM`.** O lançamento é capturado dentro de `carregar`, que imprime `LOCAL` e
relança a mesma exceção. Antes de ela sair do método, o bloco `finally`
imprime `SAIDA`.

No chamador, `IllegalArgumentException` é compatível com `RuntimeException`.
O `catch` externo imprime `CLIENTE`, e a execução continua até `FIM`.
`PRONTO` é saltado porque `carregar()` terminou lançando a exceção.

```text
LOCAL SAIDA CLIENTE FIM
```

## Q13 — Prêmio condicionado ao retorno do colaborador

**Resposta `2`.** Na primeira chamada, a bateria está disponível. Ela recupera 2 unidades
de energia, fica indisponível e devolve `true`. `InteracaoPremiada` então
acrescenta 2 pontos.

Na segunda chamada, a mesma bateria devolve `false` imediatamente. A camada
externa também retorna antes de conceder o prêmio. O jogador termina com
2 pontos, e a bateria só produz seu efeito uma vez.

## Q14 — Cast e classe do objeto

**Resposta A.** A sala começa com uma bateria no índice 0 e uma moeda no índice 1.
O acesso à lista é válido, mas `objeto` alcança uma `Moeda`.

O cast para `Bateria` é aceito na compilação e lança `ClassCastException`
quando executado. Ele não converte uma moeda em bateria. A atribuição a
`bateria` não termina, e a impressão seguinte não é alcançada.

## Q15 — Contrato de gasto na substituição

**Resposta D.** `aceito` recebe **`false`**. O cliente solicita 4 unidades de um jogador
que possui energia 4. Pelo comportamento de `Jogador.gastar`, esse gasto
positivo e coberto pela energia deveria ser aceito.

A sobrescrita encaminha `quantidade + 1`, isto é, 5, a `super.gastar`.
A base recusa o gasto por insuficiência e devolve `false`. A subclasse passa
a rejeitar uma solicitação que a base garantia aceitar, quebrando essa
garantia de substituição. A energia permanece em 4 e não há lançamento de
exceção nesse caminho da implementação original.

## Q16 — Alteração de estado antes da exceção

**Resposta `-2`.** Na proposta, `insuficiente` recebe `true`, pois 6 é maior que a energia 4.
Em seguida, `energia -= quantidade` altera o campo para `4 - 6 = -2`.
Só depois o método lança a exceção.

O `catch` consulta o campo já alterado e imprime `-2`. Lançar ou capturar
uma exceção não desfaz automaticamente atribuições executadas anteriormente.
Uma validação que precisa impedir esse efeito deve acontecer antes da alteração.

## Q17 — Teste que distingue as duas implementações

**Resposta E.** O teste E começa com energia 2, recupera 4 e espera 6. O código original
calcula `Math.min(10, 2 + 4)`, obtendo 6. A alteração atribui diretamente 10,
fazendo a asserção falhar.

| Alternativa | Código original | Código alterado |
| --- | --- | --- |
| A — energia 9, recuperar 3 | 10 | 10 |
| B — energia 4, recuperar 0 | 4 | 4 |
| C — energia 10, recuperar 2 | 10 | 10 |
| D — energia 4, recuperar -2 | 4 | 4 |
| E — energia 2, recuperar 4 | 6 | 10 |

Os demais testes observam casos em que as duas versões produzem o mesmo valor.
O incremento abaixo do teto revela a alteração indevida.

## Q18 — Regressão causada por estado entre consultas

**Resposta C.** A primeira chamada, `tarifa.calcular(true)`, altera o campo `comum`
de 3 para 7. A chamada seguinte, `calcular(false)`, conserva esse campo
e devolve 7. O teste C espera 3 e falha, revelando que a entrada comum
perdeu seu custo original após uma consulta de atalho.

A passa porque consulta a entrada comum antes de qualquer alteração.
B e D verificam retornos de atalho que continuam corretos. E espera 7
para a entrada comum e, por isso, aceita o comportamento defeituoso.
A sequência de chamadas na mesma instância é necessária para expor essa falha.

## Q19 — Comportamento no limite da condição

**Resposta C.** Para `pontos = 10`, o código atual usa `pontos >= 10` e devolve 12.
A proposta usa `pontos > 10`, que é falso nesse limite, e devolve 10.

| Argumento | Código atual | Proposta |
| --- | --- | --- |
| 0 | 0 | 0 |
| 9 | 9 | 9 |
| 10 | 12 | 10 |
| 11 | 13 | 13 |
| 20 | 22 | 22 |

A extração para `bonus` alterou a inclusão do limite. Para preservar o
comportamento anterior, o método extraído precisaria manter a condição `>= 10`.

## Q20 — Validação antes dos retornos e efeitos

**Resposta B.** A verificação deve ocupar a **posição 1**, antes da guarda de
disponibilidade. Assim, `null` provoca `IllegalArgumentException` tanto
num coletável disponível quanto num coletável já consumido.

Na posição 2, só os consumidos passariam pela validação. Na posição 3,
os consumidos retornariam `false` antes de verificar `null`. Nas posições
4 e 5, a chamada a `aplicar` já teria ocorrido, podendo produzir uma
`NullPointerException` antes da validação.

Com jogador não nulo, a verificação inicial permite seguir o fluxo original,
preservando a recusa dos consumidos e o efeito dos disponíveis.
