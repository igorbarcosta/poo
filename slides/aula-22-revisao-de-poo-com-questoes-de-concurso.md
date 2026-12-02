---
marp: true
theme: poo
size: 16:9
paginate: true
lang: pt-BR
style: |
  section.activity {
    padding-top: 48px;
  }
  section.activity h2,
  section.compact-code h2 {
    margin: 0.28em 0 0.45em;
  }
  section.activity > :is(p, ul, ol),
  section.compact-code > :is(p, ul, ol) {
    margin: 0.3em 0;
  }
  section.activity > :is(pre, marp-pre),
  section.compact-code > :is(pre, marp-pre) {
    margin: 0.45em 0;
  }
---

<!-- _class: section lead -->

# Aula 22 — Revisão de POO com questões de concurso

<div class="statement">Que evidência no código sustenta a resposta?</div>

<!-- Roteiro canônico: docs/aulas/aula-22-revisao-de-poo-com-questoes-de-concurso.md.
90 min: questões 1–6 (20), 7–13 (27), 14–20 (38) e síntese (5).
As questões são adaptações. Os cadernos e gabaritos estão no roteiro.
Dar mais tempo a 7, 14–16 e 20. -->

---

## Como responder a cada questão

1. Registre sua alternativa ou previsão.
2. Aponte a linha, o valor ou a regra que sustenta a resposta.
3. Compare sua justificativa com a resolução.

Em cada cenário, as classes estão no mesmo pacote. Os trechos do cliente
ficam dentro de um método. Considere disponíveis os imports de coleções e JUnit.

**IA Nível 1 — Tutor.** Primeiro, responda individualmente.

---

<!-- _class: activity -->

<div class="chapter">Questão 1 · Banrisul 2025, Q51</div>

## Quantos placares existem?

```java
class Placar {
    private int pontos = 0;
    void marcar() { pontos++; }
    int total() { return pontos; }
}

Placar daCasa = new Placar();
Placar visitante = new Placar();
daCasa.marcar();
```

**A.** Duas instâncias distintas. · **B.** Uma instância criada pela classe.  
**C.** Uma instância porque o tipo coincide. · **D.** Só a classe chama `marcar()`.  
**E.** Só a primeira instância tem `total()`.

---

<div class="chapter">Questão 1 · Resolução</div>

## Cada chamada a `new` cria um placar

**A. Duas instâncias distintas.**

| Referência | `total()` ao final |
| --- | ---: |
| `daCasa` | 1 |
| `visitante` | 0 |

As duas instâncias têm os mesmos métodos e cada uma guarda seu próprio
campo `pontos`.

---

<!-- _class: activity -->

<div class="chapter">Questão 2 · IFRS, Edital 19/2016, Q28</div>

## O que existe dentro do array?

```java
class Ficha {
    private int numero;
    void definirNumero(int numero) { this.numero = numero; }
}

Ficha[] fichas = new Ficha[3];         // linha 1
for (int i = 0; i < fichas.length; i++) {
    fichas[i].definirNumero(i + 1);     // linha 3
}
```

**I.** A primeira chamada da linha 3 lança `NullPointerException`.  
**II.** A linha 1 cria três fichas. · **III.** `Ficha fichas[]` tem o mesmo efeito.

**A.** I · **B.** III · **C.** I e III · **D.** I e II · **E.** II e III

---

<div class="chapter">Questão 2 · Resolução</div>

## O array guarda três referências nulas

**C. I e III.** O tipo de cada posição é `Ficha`. O `new` da linha 1 cria
o array e inicializa suas posições com `null`. A primeira falha é em `fichas[0]`.

Para criar uma ficha em cada posição, inclua uma linha dentro do laço.

```java
fichas[i] = new Ficha();
fichas[i].definirNumero(i + 1);
```

Agora cada posição aponta para uma ficha distinta, numerada de 1 a 3.

---

<!-- _class: activity -->

<div class="chapter">Questão 3 · FGV, COMPESA 2014, Q42</div>

## Quais chamadas compilam?

```java
class Painel {
    private static final int VERSAO = 2;
    static int versao() { return VERSAO; }
    int lerVersao() { return VERSAO; }
}

// Avalie cada chamada separadamente.
Painel.versao();             // 1
Painel.lerVersao();          // 2
new Painel().lerVersao();    // 3
```

**A.** Só 2 · **B.** Todas · **C.** Só 1 · **D.** 1 e 3 · **E.** 2 e 3

---

<div class="chapter">Questão 3 · Resolução</div>

## A chamada de instância precisa de um objeto

**D. As chamadas 1 e 3 compilam.** As duas retornam 2.

- `Painel.versao()` usa a classe para chamar o método estático.
- `new Painel().lerVersao()` fornece o objeto que recebe a chamada.
- `Painel.lerVersao()` não fornece esse objeto e falha na compilação.

---

<!-- _class: activity -->

<div class="chapter">Questão 4 · FGV, COMPESA 2014, Q43</div>

## Quem pode chamar o construtor?

A própria classe deve poder chamar seu único construtor. Outras classes
de topo, inclusive no mesmo pacote, devem ficar sem acesso direto.

```java
public class Registro {
    /* visibilidade */ Registro() { }
}
```

**A.** Tornar a classe `final`. · **B.** Usar construtor `protected`.  
**C.** Usar construtor `private`. · **D.** Omitir o construtor.  
**E.** Manter acesso de pacote.

---

<div class="chapter">Questão 4 · Resolução</div>

## O acesso é definido no construtor

**C. Declare o construtor como `private`.**

```java
public class Registro {
    private Registro() { }
}
```

- `protected` e acesso de pacote permitem a chamada por outras classes do pacote.
- Se o construtor for omitido, a classe pública recebe um construtor padrão público.
- `final` impede criar subclasses.

---

<!-- _class: activity -->

<div class="chapter">Questão 5 · IFMT, Edital 02/2023, Q46</div>

## A subclasse pode alterar o campo diretamente?

```java
class Estoque {
    private int quantidade = 0;
    protected void adicionar(int unidades) { quantidade += unidades; }
    int consultar() { return quantidade; }
}

class EstoquePromocional extends Estoque {
    void receberPacote() { adicionar(3); }
}
```

**I.** Trocar a chamada por `quantidade += 3` causa erro.  
**II.** A subclasse depende de um método `private` para alterar o campo.  
**III.** Se `adicionar` somar o dobro das unidades, o estoque novo chega a 6.

**A.** Nenhuma · **B.** I e II · **C.** II e III · **D.** I e III · **E.** Todas

---

<div class="chapter">Questão 5 · Resolução</div>

## A superclasse altera o próprio campo

**D. I e III.**

`EstoquePromocional` chama `adicionar(3)`, que é `protected`. O corpo do
método está em `Estoque`, onde o campo privado é acessível.

Com a soma original, o estoque vai de 0 a 3. Se `adicionar` somar
`unidades * 2`, o mesmo pacote leva de 0 a 6.

---

<!-- _class: compact-code -->

<div class="chapter">Questão 6 · Código de consulta</div>

## Duas carteiras calculam o valor disponível

```java
class Carteira {
    public int saldo;
    Carteira(int inicial) {
        if (inicial < 0) throw new IllegalArgumentException();
        saldo = inicial;
    }
    int disponivel() { return saldo; }
}
final class CarteiraComLimite extends Carteira {
    CarteiraComLimite(int inicial) { super(inicial); }
    @Override int disponivel() { return saldo + 30; }
}
```

---

<!-- _class: activity -->

<div class="chapter">Questão 6 · IFMT, Edital 02/2023, Q50</div>

## Qual linha contorna a regra do saldo?

O saldo armazenado deve ser maior ou igual a zero.

```java
Carteira carteira = new CarteiraComLimite(100);
int antes = carteira.disponivel();
carteira.saldo = -5;
```

**I.** A classe com limite pode ser estendida. · **II.** A última linha compila e viola a regra. · **III.** `antes` vale 130.

**A.** Nenhuma · **B.** I e II · **C.** II e III · **D.** I e III · **E.** Todas

---

<div class="chapter">Questão 6 · Resolução</div>

## A atribuição ao campo ignora a validação

**C. II e III.**

| Trecho | Efeito |
| --- | --- |
| `final class CarteiraComLimite` | Impede estender essa classe. |
| `carteira.disponivel()` | Executa a versão da carteira com limite e devolve 130. |
| `carteira.saldo = -5` | Escreve −5 no campo público sem passar pelo construtor. |

---

<!-- _class: activity -->

<div class="chapter">Responsabilidades e contratos · Questão 7 · FGV, Câmara 2023, Q13</div>

## Quem verifica cada regra do pedido?

Duas telas podem solicitar a mesma edição. A tela apenas encaminha o pedido.

```java
class Pedido {
    private boolean aberto;
    private List<ItemPedido> itens;
}

class ItemPedido {
    private int quantidade;
}
```

**I.** Só edita se o pedido estiver aberto.  
**II.** A quantidade recebida deve ser positiva.

**A.** I no item, II no pedido · **B.** I no pedido, II no item  
**C.** Ambas na tela · **D.** Ambas no item · **E.** I no pedido, II numa tela

<!-- Pedir o par de classes e a informação de que cada uma precisa. -->

---

<div class="chapter">Questão 7 · Resolução</div>

## O pedido autoriza a edição e o item protege a quantidade

**B. I em `Pedido` e II em `ItemPedido`.**

- `Pedido` consulta `aberto`, localiza o item e solicita a mudança.
- `ItemPedido` aceita a nova quantidade somente quando ela é positiva.

As duas telas usam a mesma colaboração. A regra da quantidade também
vale quando a operação do item é chamada diretamente.

---

<!-- _class: activity -->

<div class="chapter">Questão 8 · Banrisul 2025, Q55</div>

## Entre quais classes há composição?

O catálogo cria o produto. Vários pedidos podem referenciá-lo.
Cada item existe como parte de um único pedido.

```java
class Pedido {
    private final List<ItemPedido> itens = new ArrayList<>();
    void incluir(Produto produto) { itens.add(new ItemPedido(produto)); }
}
class ItemPedido {
    private final Produto produto;
    ItemPedido(Produto produto) { this.produto = produto; }
}
```

**A.** Produto → Pedido · **B.** ItemPedido → Pedido · **C.** Pedido → Produto  
**D.** Pedido → ItemPedido · **E.** ItemPedido → Produto

---

<div class="chapter">Questão 8 · Resolução</div>

## O pedido cria e mantém seus itens

**D. `Pedido` compõe `ItemPedido`.**

- `incluir(...)` cria o item e o guarda em `itens`.
- O produto vem do catálogo e pode ter várias referências.
- `final` no campo `produto` impede trocar a referência no item. O produto
  continua tendo vida própria no catálogo.

---

<!-- _class: compact-code -->

<div class="chapter">Questão 9 · Código de consulta</div>

## Duas implementações calculam o rendimento

```java
interface RegraRendimento { int calcular(int valor); }
class RendimentoFixo implements RegraRendimento {
    public int calcular(int valor) { return 10; }
}
class RendimentoPercentual implements RegraRendimento {
    public int calcular(int valor) { return valor / 5; }
}
```

---

<!-- _class: activity -->

<div class="chapter">Questão 9 · IFMT, Edital 101/2022, Q35</div>

## Onde é escolhida a regra de cálculo?

```java
class Simulador {
    private final RegraRendimento regra;
    Simulador(RegraRendimento regra) { this.regra = regra; }
    int projetar(int valor) { return valor + regra.calcular(valor); }
}
new Simulador(new RendimentoFixo()).projetar(100);
new Simulador(new RendimentoPercentual()).projetar(100);
```

**A.** No teste do valor · **B.** Na interface · **C.** Sempre fixa  
**D.** No cliente, que a fornece ao construtor · **E.** Na subclasse de `Simulador`

---

<div class="chapter">Questão 9 · Resolução</div>

## O cliente fornece o colaborador pelo construtor

**D.** `Simulador` armazena a referência e chama `regra.calcular(valor)`
pelo contrato `RegraRendimento`.

| Objeto fornecido | `calcular(100)` | `projetar(100)` |
| --- | ---: | ---: |
| `RendimentoFixo` | 10 | 110 |
| `RendimentoPercentual` | 20 | 120 |

O construtor é o ponto em que a implementação passa a fazer parte da colaboração.

---

<!-- _class: activity compact-code -->

<div class="chapter">Questão 10 · FGV, CGU 2022, Q50</div>

## O cast muda o método executado?

```java
interface Emissor { void emitir(); }
interface Confirmador { void confirmar(); }
interface Canal extends Emissor, Confirmador { }

class EmissorPadrao implements Emissor {
    public void emitir() { System.out.println("PADRÃO"); }
}
class EmissorDaSala extends EmissorPadrao implements Canal {
    @Override public void emitir() { System.out.println("SALA"); }
    public void confirmar() { System.out.println("OK"); }
}
EmissorPadrao emissor = (EmissorPadrao) new EmissorDaSala();
emissor.emitir();
```

**A.** `Canal` não compila · **B.** `PADRÃO` · **C.** `SALA` · **D.** `OK` · **E.** Exceção no cast

---

<div class="chapter">Questão 10 · Resolução</div>

## A referência ainda chega ao mesmo objeto

**C. Imprime `SALA`.**

| Tipo declarado da variável | Classe do objeto |
| --- | --- |
| `EmissorPadrao` | `EmissorDaSala` |

O tipo declarado permite chamar `emitir()`. A implementação executada
pertence ao objeto `EmissorDaSala`. A chamada `emissor.confirmar()`
não compilaria por essa variável.

---

<!-- _class: compact-code -->

<div class="chapter">Questão 11 · Código de consulta</div>

## Três classes registram uma etapa

```java
class Etapa {
    void registrar() { System.out.print("BASE "); }
}

class EtapaValidada extends Etapa {
    @Override void registrar() { System.out.print("VALIDADA "); }
}

class EtapaAuditada extends EtapaValidada {
    @Override void registrar() {
        super.registrar();
        System.out.print("AUDITADA ");
    }
}
```

---

<!-- _class: activity -->

<div class="chapter">Questão 11 · Fundatec, IFC 2026, Q49</div>

## Em que ordem as etapas aparecem?

```java
Etapa primeira = new EtapaValidada();
Etapa segunda = new EtapaAuditada();
primeira.registrar();
segunda.registrar();
```

A versão auditada chama `super.registrar()` antes de imprimir `AUDITADA`.

**A.** `BASE BASE` · **B.** `VALIDADA VALIDADA` · **C.** `VALIDADA AUDITADA`  
**D.** `VALIDADA VALIDADA AUDITADA` · **E.** `BASE VALIDADA AUDITADA`

---

<div class="chapter">Questão 11 · Resolução</div>

## A etapa auditada executa duas impressões

**D. `VALIDADA VALIDADA AUDITADA`.**

| Chamada no cliente | Caminho | Saída |
| --- | --- | --- |
| `primeira.registrar()` | `EtapaValidada.registrar()` | `VALIDADA` |
| `segunda.registrar()` | `EtapaAuditada.registrar()` chama `super.registrar()` | `VALIDADA AUDITADA` |

O `super` na classe auditada chama a implementação de sua superclasse imediata.

---

<!-- _class: activity -->

<div class="chapter">Questão 12 · FGV, Dataprev 2024, Q49</div>

## O cliente continua funcionando após a troca?

**Contrato:** `emitir()` imprime um aviso e termina normalmente.

```java
class Alerta {
    void emitir() { System.out.println("Aviso geral"); }
}
class AlertaSonoro extends Alerta {
    @Override void emitir() { System.out.println("Campainha"); }
}
Alerta alerta = new AlertaSonoro();
alerta.emitir();
System.out.println("PRONTO");
```

**A.** Sobrescrita proibida · **B.** Mensagem diferente viola a regra  
**C.** Imprime `Campainha` e `PRONTO` · **D.** Exige texto idêntico · **E.** Deve lançar exceção

---

<div class="chapter">Questão 12 · Resolução</div>

## O texto varia e o contrato continua valendo

**C. O cliente imprime `Campainha` e depois `PRONTO`.**

O contrato permite escolher o texto do aviso. Ele exige que a chamada termine
normalmente. Se `emitir()` lançar uma exceção e o cliente não a capturar,
a linha de `PRONTO` não executa.

<!-- A banca chama essa ideia de substituição de Liskov. Usar o contrato
visível como critério da discussão. -->

---

<!-- _class: compact-code -->

<div class="chapter">Questão 13 · Código de consulta</div>

## O método captura a falha e a relança

```java
class FalhaDeLeitura extends RuntimeException { }
class EntradaInvalida extends FalhaDeLeitura { }

static void importar() {
    try {
        throw new EntradaInvalida();
    } catch (EntradaInvalida erro) {
        System.out.print("LOCAL ");
        throw erro;
    } finally {
        System.out.print("FECHOU ");
    }
}
```

---

<!-- _class: activity -->

<div class="chapter">Questão 13 · Fundatec, IFC 2026, Q42</div>

## Em que ordem as mensagens aparecem?

```java
try {
    importar();
} catch (FalhaDeLeitura erro) {
    System.out.print("CLIENTE ");
}
```

`importar()` lança `EntradaInvalida`. No método, o `catch` imprime `LOCAL`
e relança. O `finally` imprime `FECHOU`. O `catch` externo também captura
subclasses de `FalhaDeLeitura`.

**A.** `LOCAL FECHOU CLIENTE` · **B.** `LOCAL CLIENTE FECHOU`  
**C.** `FECHOU LOCAL CLIENTE` · **D.** `LOCAL FECHOU` · **E.** `FECHOU CLIENTE`

---

<div class="chapter">Questão 13 · Resolução</div>

## A saída do método executa o `finally`

**A. `LOCAL FECHOU CLIENTE`.**

1. O `catch` de `importar()` imprime `LOCAL` e relança `erro`.
2. O `finally` imprime `FECHOU` antes de a exceção sair do método.
3. O cliente captura a exceção e imprime `CLIENTE`.

---

<!-- _class: compact-code -->

<div class="chapter">Questão 14 · Código de consulta</div>

## A pilha registra o índice da próxima inserção

`clear()` esvazia a lista. `add(indice, valor)` aceita índices de 0
até `size()`, inclusive. Fora desse intervalo, lança exceção.

```java
class Pilha extends ArrayList<Integer> {
    private int proximoIndice = 0;

    void empilhar(int valor) {
        add(proximoIndice, valor);
        proximoIndice++;
    }
}
```

---

<!-- _class: activity -->

<div class="chapter">Diagnóstico e testes · Questão 14 · IFMT, Edital 101/2022, Q36</div>

## O que acontece quando o cliente usa a pilha?

```java
Pilha pilha = new Pilha();
pilha.empilhar(7);
pilha.empilhar(8);
pilha.clear();
pilha.empilhar(9);
System.out.println(pilha);
```

**A.** `[7, 8]` · **B.** `[7, 8, 9]` · **C.** `[9]` · **D.** `[]` · **E.** Exceção antes de imprimir

---

<div class="chapter">Questão 14 · Resolução</div>

## A limpeza deixa o próximo índice em 2

**E. `IndexOutOfBoundsException` antes da impressão.**

| Operação concluída | Tamanho da lista | `proximoIndice` |
| --- | ---: | ---: |
| `empilhar(7)` | 1 | 1 |
| `empilhar(8)` | 2 | 2 |
| `clear()` | 0 | 2 |

`empilhar(9)` tenta `add(2, 9)`. Na lista vazia, só o índice 0 é aceito.

---

<!-- _class: activity -->

<div class="chapter">Questão 15 · IFMT, Edital 101/2022, Q37</div>

## Por que a pilha chega a esse estado?

```java
class Pilha extends ArrayList<Integer> {
    private int proximoIndice = 0;
    void empilhar(int valor) {
        add(proximoIndice, valor);
        proximoIndice++;
    }
}
```

Depois de empilhar 7 e 8, o cliente chama `pilha.clear()`.

**I.** `clear()` é ignorado porque `Pilha` não o declara.  
**II.** A herança expõe ao cliente uma operação sobre o armazenamento.  
**III.** O próximo índice fica incompatível com o tamanho da lista.

**A.** Todas · **B.** I e II · **C.** II e III · **D.** I e III · **E.** Nenhuma

---

<div class="chapter">Questão 15 · Resolução</div>

## O cliente usa uma operação pública herdada

**C. II e III.**

O `clear()` herdado esvazia a lista. Só `empilhar()` atualiza
`proximoIndice` no trecho apresentado. Depois da limpeza, o tamanho é
0 e o campo vale 2.

A pilha ficou acoplada à API de `ArrayList`. Sua regra depende de que
ninguém use uma operação pública herdada que altere apenas a lista.

---

<!-- _class: activity compact-code -->

<div class="chapter">Questão 15 · Comparação com composição</div>

## Qual daquelas chamadas a nova pilha oferece?

```java
class PilhaPorComposicao {
    private final List<Integer> valores = new ArrayList<>();
    void empilhar(int valor) { valores.add(valor); }
    void esvaziar() { valores.clear(); }
    int tamanho() { return valores.size(); }
}

PilhaPorComposicao pilha = new PilhaPorComposicao();
pilha.empilhar(7);
pilha.empilhar(8);
pilha.clear();
pilha.empilhar(9);
System.out.println(pilha.tamanho());
```

A linha com `clear()` compila? Qual tamanho sai se a linha usar `esvaziar()`?

---

<div class="chapter">Questão 15 · Resolução da comparação</div>

## A composição deixa a pilha controlar sua API

**`pilha.clear()` não compila.** A lista é privada e o tipo
`PilhaPorComposicao` oferece `esvaziar()`.

**Com `esvaziar()`, imprime 1.** A sequência dos valores é
`[7]` → `[7, 8]` → `[]` → `[9]`. O tamanho vem da lista, que
também administra a posição da próxima inserção.

---

<!-- _class: compact-code -->

<div class="chapter">Questão 16 · Código de consulta</div>

## O saque pode ser aceito ou recusado

```java
class Conta {
    private int saldo;

    Conta(int saldoInicial) { saldo = saldoInicial; }

    void sacar(int valor) {
        if (valor > saldo) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        saldo -= valor;
    }

    int saldoAtual() { return saldo; }
}
```

---

<!-- _class: activity -->

<div class="chapter">Questão 16 · Fundatec, IFC 2026, Q51</div>

## O que as asserções verificam?

```java
Conta conta = new Conta(120);
conta.sacar(50);
assertEquals(70, conta.saldoAtual());
assertThrows(IllegalArgumentException.class, () -> conta.sacar(90));
```

`assertThrows` executa a operação passada em `() -> ...` e verifica o tipo
da exceção. Em `sacar`, a verificação de saldo precede a subtração.

**A.** Recusa saque negativo. · **B.** Verifica somente a exceção.  
**C.** Verifica o saldo após o saque aceito e a exceção na recusa.  
**D.** Falha porque 90 é menor que o saldo inicial.  
**E.** Confere o saldo em 70 depois da recusa.

---

<div class="chapter">Questão 16 · Resolução</div>

## O teste consulta o saldo antes da recusa

**C.** `assertEquals` consulta o saldo depois do saque de 50. De 120, sobra 70.
O saque de 90 é recusado e `assertThrows` confere a exceção.

| Momento | O que o teste observa |
| --- | --- |
| Após sacar 50 | O saldo vale 70. |
| Ao tentar sacar 90 | Foi lançada `IllegalArgumentException`. |

Falta uma observação do saldo após o saque recusado.

---

<!-- _class: activity -->

<div class="chapter">Questão 16 · Revisão de uma sugestão de IA</div>

## Que asserção revela o efeito da mudança?

```java
// Corpo sugerido para sacar(int valor)
boolean semSaldo = valor > saldo;
saldo -= valor;
if (semSaldo) {
    throw new IllegalArgumentException("Saldo insuficiente");
}
```

O cenário continua o mesmo. A conta começa com 120, saca 50 e tenta sacar 90.

Qual asserção, logo depois de `assertThrows`, passa na versão original
e falha na sugestão? Que saldo a sugestão deixa na conta?

---

<div class="chapter">Questão 16 · Resolução da revisão</div>

## A exceção não desfaz a subtração

```java
assertEquals(70, conta.saldoAtual());
```

- **Original:** recusa antes de subtrair. O saldo fica em **70**.
- **Sugestão:** subtrai 90 de 70 e só depois lança a exceção. O saldo fica em **−20**.

As duas asserções originais passam nas duas versões. A terceira distingue
qual delas preserva o estado na recusa.

---

<!-- _class: activity -->

<div class="chapter">Questão 17 · FGV, IBGE 2016, Q47</div>

## Que linha prepara, executa e confere?

Use a mesma classe `Conta` da questão 16.

```java
Conta conta = new Conta(80);           // linha 1
conta.sacar(30);                       // linha 2
assertEquals(50, conta.saldoAtual());  // linha 3
```

Qual sequência corresponde a **Arrange**, **Act** e **Assert**?

**A.** 2, 1, 3 · **B.** 1, 2, 3 · **C.** 1, 3, 2 · **D.** 3, 2, 1 · **E.** 2, 3, 1

---

<div class="chapter">Questão 17 · Resolução</div>

## O teste separa preparação, ação e resultado

**B. 1, 2, 3.**

| Etapa | O que acontece |
| --- | --- |
| **Arrange** · 1 | Prepara a conta com 80. |
| **Act** · 2 | Executa o saque de 30. |
| **Assert** · 3 | Confere se o resultado é 50. |

---

<!-- _class: activity -->

<div class="chapter">Questão 18 · Cebraspe, PCDF, item 65</div>

## O teste cobre o comportamento anterior?

O requisito acrescentou frete expresso de 20 e manteve o frete comum em 8.

```java
int frete(boolean expresso) {
    if (expresso) {
        return 20;
    }
    return 10;
}

assertEquals(20, frete(true)); // único teste da versão nova
```

**Certo ou errado?** O teste basta para verificar que o frete comum foi preservado.

Qual chamada e resultado esperado verificariam a regra anterior?

---

<div class="chapter">Questão 18 · Resolução</div>

## O teste novo só observa o frete expresso

**Errado.** O teste atual passa porque `frete(true)` devolve 20.
O frete comum devolve 10, embora devesse continuar em 8.

```java
assertEquals(8, frete(false));
```

Esse teste de regressão falha na versão nova e identifica a quebra
da regra que deveria permanecer.

---

<!-- _class: activity -->

<div class="chapter">Questão 19 · Cebraspe, SLU-DF 2019, item 100</div>

## Qual mudança mantém o total na faixa de corte?

A entrega custa 10 abaixo de 100 e é gratuita a partir de 100.
Compare os corpos de `totalComEntrega(int subtotal)`.

```java
return subtotal + (subtotal < 100 ? 10 : 0); // Atual
return subtotal + calcularEntrega(subtotal); // Proposta A
// calcularEntrega(n) devolve n < 100 ? 10 : 0
return subtotal + (subtotal <= 100 ? 10 : 0); // Proposta B
```

**Certo ou errado?** A e B preservam o comportamento.  
Qual o total em cada versão para `subtotal = 100`?

---

<div class="chapter">Questão 19 · Resolução</div>

## A entrada de fronteira distingue as propostas

**Errado.**

| Versão | Total para subtotal 100 | O que acontece |
| --- | ---: | --- |
| Atual | 100 | `100 < 100` é falso. |
| A | 100 | O método extraído mantém a comparação original. |
| B | 110 | `100 <= 100` é verdadeiro e cobra 10. |

A é uma refatoração. B muda o comportamento na fronteira.

---

<!-- _class: activity -->

<div class="chapter">Questão 20 · Instituto AOCP, IFCE 2026, Q27</div>

## Qual edição preserva as duas mensagens?

Mantenha a regra de lotação em um só lugar. Quais respostas as duas
operações devem preservar para `vagas = -1`, `0` e `2`?

```java
String confirmarPresencial(int vagas) {
    if (vagas <= 0) return "Lotado";
    return "Presencial";
}
String confirmarRemota(int vagas) {
    if (vagas <= 0) return "Lotado";
    return "Remota";
}
```

**A.** Usar `vagas == 0` nos dois · **B.** Extrair `estaLotada(vagas)` com `vagas <= 0`  
**C.** Usar o resultado do presencial no remoto  
**D.** Remover a guarda do remoto · **E.** Manter as guardas e usar `"Confirmado"`

---

<div class="chapter">Questão 20 · Resolução</div>

## Só o critério de lotação precisa ser compartilhado

**B.** Os dois métodos passam a consultar `estaLotada(vagas)`.

```java
boolean estaLotada(int vagas) {
    return vagas <= 0;
}
```

| Vagas | Presencial | Remota |
| ---: | --- | --- |
| −1 | `Lotado` | `Lotado` |
| 0 | `Lotado` | `Lotado` |
| 2 | `Presencial` | `Remota` |

---

<!-- _class: synthesis -->

## O que sustenta uma boa resposta?

- **Previsão.** Siga as referências e as mudanças no estado.
- **Decisão de projeto.** Localize a regra e quem precisa cumpri-la.
- **Correção.** Escolha uma entrada em que as versões produzam
  resultados diferentes e transforme-a em teste.

<!-- Retomar os três casos mais demorados: índice após clear(), saldo
após recusa e subtotal na fronteira. Cada um dá um teste observável. -->
