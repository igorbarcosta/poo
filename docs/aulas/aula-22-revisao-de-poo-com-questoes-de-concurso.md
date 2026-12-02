# Aula 22 — Revisão de POO com questões de concurso

**Slides:** [Apresentação HTML](../slides/rendered/aula-22-revisao-de-poo-com-questoes-de-concurso.html) · [PDF](../slides/rendered/aula-22-revisao-de-poo-com-questoes-de-concurso.pdf)

Nesta revisão, você vai prever o que um trecho de Java faz, localizar regras
no código e usar testes para julgar mudanças. As 20 questões são adaptações
de itens de concurso. Cada uma traz o código e as condições da versão usada
nesta aula. Os links levam ao item original e, quando disponível, ao gabarito
consultado.

Marque a resposta e anote a linha, o estado ou a regra que a sustenta antes de
abrir **Ver resposta**. Considere os cenários independentes, salvo quando uma
questão indicar que usa o mesmo código da anterior. Em cada cenário, as
classes estão no mesmo pacote. Os trechos do cliente ficam dentro de um
método e os imports de coleções e asserções de JUnit estão disponíveis.

!!! lesson-question "Pergunta central"

    Que evidência no código permite defender sua resposta?

!!! lesson-objectives "Ao final desta aula, você deve conseguir"

    - Distinguir objetos, referências, tipos e estado compartilhado.
    - Localizar responsabilidades e comparar colaborações pelo seu comportamento.
    - Rastrear chamadas, efeitos no estado e caminhos de exceção.
    - Diagnosticar um defeito, propor uma correção localizada e escolher um teste que a verifique.

!!! info "Uso de IA — Nível 1 — Tutor"

    Registre sua primeira resposta individualmente. Depois da tentativa, você
    pode usar IA para esclarecer conceitos ou mensagens de erro.

<!-- bloco-didatico: 22.1 | estimativa: 20 min -->

## Que objetos existem e quem pode mudar seu estado?

### 1. Classe e instâncias

```java
class Placar {
    private int pontos = 0;

    void marcar() { pontos++; }
    int total() { return pontos; }
}

// No programa cliente
Placar daCasa = new Placar();
Placar visitante = new Placar();
daCasa.marcar();
```

Qual descrição corresponde ao trecho?

- **A.** `Placar` define estado e comportamento. `daCasa` e `visitante` apontam para instâncias distintas.
- **B.** A declaração de `Placar` cria uma instância, que as duas variáveis compartilham.
- **C.** As variáveis apontam para a mesma instância porque têm o mesmo tipo.
- **D.** Como os campos são privados, o método `marcar()` só pode ser chamado dentro de `Placar`.
- **E.** O método `total()` pertence a uma instância específica e, por isso, só existe na primeira criada.

[Banrisul 2025 · questão 51][banrisul-q]

??? "Ver resposta"

    **A.** A classe declara o campo e os métodos. Cada `new` cria um
    objeto com seu próprio campo. No fim, `daCasa.total()` dá 1 e
    `visitante.total()` dá 0. [Gabarito original][banrisul-g]

### 2. Um array já contém os objetos?

```java
class Ficha {
    private int numero;

    void definirNumero(int numero) { this.numero = numero; }
}

// No programa cliente
Ficha[] fichas = new Ficha[3];                // linha 1
for (int i = 0; i < fichas.length; i++) {
    fichas[i].definirNumero(i + 1);           // linha 3
}
```

- **I.** Ao chegar pela primeira vez à linha 3, ocorre `NullPointerException`.
- **II.** A linha 1 executa o construtor de `Ficha` três vezes.
- **III.** Usar `Ficha fichas[]` na linha 1 tem o mesmo efeito.

Quais afirmações estão corretas?

- **A.** Só I.
- **B.** Só III.
- **C.** I e III.
- **D.** I e II.
- **E.** II e III.

[IFRS, Edital 19/2016 · questão 28][ifrs-q]

??? "Ver resposta"

    **C.** O array tem três posições de referência, todas com `null`. A
    primeira chamada tenta usar `fichas[0]` na linha 3. As duas posições
    possíveis dos colchetes na declaração têm o mesmo efeito.

    Uma correção é executar `fichas[i] = new Ficha();` imediatamente antes
    da chamada em cada iteração. Teremos três fichas independentes com os
    números 1, 2 e 3. [Gabarito original][ifrs-g]

### 3. Em qual objeto a chamada executa?

```java
class Painel {
    private static final int VERSAO = 2;

    static int versao() { return VERSAO; }
    int lerVersao() { return VERSAO; }
}

// Considere separadamente estas três expressões.
Painel.versao();
Painel.lerVersao();
new Painel().lerVersao();
```

Qual descrição sobre a compilação está correta?

- **A.** Só a segunda chamada compila.
- **B.** As três chamadas compilam.
- **C.** Só a primeira chamada compila.
- **D.** A primeira e a terceira chamadas compilam.
- **E.** A segunda e a terceira chamadas compilam.

[FGV, COMPESA 2014 · questão 42, tipo 1][compesa-q]

??? "Ver resposta"

    **D.** A primeira chama o método estático usando o nome da classe.
    A terceira tem um objeto para receber a chamada de instância. A
    segunda tenta chamar um método de instância sem fornecer esse objeto.
    As duas chamadas válidas retornam 2. [Gabarito original][compesa-g]

### 4. Quem pode chamar o construtor?

O único construtor de `Registro` está no trecho abaixo. O requisito é
permitir que a própria classe chame o construtor e impedir a chamada
direta por outras classes de topo, inclusive no mesmo pacote.

```java
public class Registro {
    /* visibilidade */ Registro() { }
}
```

Qual opção atende ao requisito?

- **A.** Declarar apenas a classe como `final`.
- **B.** Declarar o construtor como `protected`.
- **C.** Declarar o construtor como `private`.
- **D.** Omitir o construtor.
- **E.** Manter o construtor sem modificador de acesso.

[FGV, COMPESA 2014 · questão 43, tipo 1][compesa-q]

??? "Ver resposta"

    **C.** `private` permite a chamada no interior de `Registro`. Sem
    modificador, o construtor seria acessível no mesmo pacote. Tornar
    a classe `final` limita a herança. [Gabarito original][compesa-g]

### 5. A subclasse pode tocar diretamente no campo?

```java
class Estoque {
    private int quantidade = 0;

    protected void adicionar(int unidades) {
        quantidade += unidades;
    }

    int consultar() { return quantidade; }
}

class EstoquePromocional extends Estoque {
    void receberPacote() {
        adicionar(3);
    }
}
```

- **I.** Dentro de `receberPacote()`, escrever `quantidade += 3` no lugar da
  chamada causa erro de compilação.
- **II.** Para alterar o campo, `EstoquePromocional` precisa chamar um método
  `private` da superclasse.
- **III.** Se `Estoque.adicionar` passar a somar `unidades * 2`, a chamada
  a `receberPacote()` fará um estoque recém-criado ficar com 6 unidades.

Quais afirmações estão corretas?

- **A.** Nenhuma afirmação.
- **B.** I e II.
- **C.** II e III.
- **D.** I e III.
- **E.** I, II e III.

[IFMT, Edital 02/2023 · questão 46, pp. 23–24][ifmt02-46]

??? "Ver resposta"

    **D.** O campo privado só pode ser alterado diretamente dentro de
    `Estoque`. A subclasse chama o método herdado `adicionar(...)`, que é
    `protected` e tem acesso ao campo. Com a mudança do corpo desse método,
    a mesma chamada passa a acrescentar 6.
    [Gabarito original][ifmt02-g]

### 6. Qual linha contorna a regra do objeto?

A regra da carteira exige que o saldo armazenado seja sempre maior ou
igual a zero. O limite de crédito pode aumentar o valor disponível.

```java
class Carteira {
    public int saldo;

    Carteira(int inicial) {
        if (inicial < 0) {
            throw new IllegalArgumentException();
        }
        saldo = inicial;
    }

    int disponivel() { return saldo; }
}

final class CarteiraComLimite extends Carteira {
    private final int limite = 30;

    CarteiraComLimite(int inicial) { super(inicial); }

    @Override
    int disponivel() { return saldo + limite; }
}

// Em uma classe cliente no mesmo pacote
Carteira carteira = new CarteiraComLimite(100);
int antes = carteira.disponivel();
carteira.saldo = -5;
```

- **I.** Outra classe pode estender `CarteiraComLimite`.
- **II.** A última linha compila e quebra a regra do saldo.
- **III.** O valor guardado em `antes` é 130.

Quais afirmações estão corretas?

- **A.** Nenhuma afirmação.
- **B.** I e II.
- **C.** II e III.
- **D.** I e III.
- **E.** I, II e III.

[IFMT, Edital 02/2023 · questão 50, pp. 27–28][ifmt02-50]

??? "Ver resposta"

    **C.** `final` impede estender `CarteiraComLimite`. Como `saldo` é
    público, a última linha consegue deixá-lo negativo sem passar pela
    validação. A primeira consulta executou a versão de
    `CarteiraComLimite.disponivel()`, que devolveu 100 + 30.
    [Gabarito original][ifmt02-g]

Uma regra protegida no objeto continua valendo quando aparece outro cliente.
A seguir, localize onde cada objeto tem informação para agir e o que precisa
saber sobre seus colaboradores.

<!-- bloco-didatico: 22.2 | estimativa: 27 min -->

## Quem decide e qual implementação executa?

### 7. Onde verificar cada regra do pedido?

Em duas telas diferentes será possível alterar a quantidade de um item.
Toda alteração deve respeitar duas regras.

- **I.** Só se permite editar enquanto o pedido estiver aberto.
- **II.** Toda quantidade recebida deve ser maior do que zero.

Considere as informações mantidas pelo modelo.

```java
class Pedido {
    private boolean aberto;
    private List<ItemPedido> itens;
}

class ItemPedido {
    private int quantidade;
}
```

Em qual opção **cada verificação acontece no objeto que possui a informação
para aplicá-la**, com a tela apenas solicitando a alteração?

- **A.** I em `ItemPedido` e II em `Pedido`.
- **B.** I em `Pedido` e II em `ItemPedido`.
- **C.** I e II em cada tela.
- **D.** I e II em `ItemPedido`, que teria sua própria cópia de `aberto`.
- **E.** I em `Pedido` e II apenas na tela que abre o pedido.

[FGV, Câmara dos Deputados 2023 · questão 13, tipo 3][camara-q]

??? "Ver resposta"

    **B.** `Pedido` tem o estado `aberto` e localiza o item. Depois de
    autorizar a edição, pede a mudança ao `ItemPedido`. O item protege
    seu campo `quantidade`. As duas telas passam pelas mesmas verificações
    quando usam a operação de `Pedido`. Mesmo um item chamado diretamente
    preserva a regra de quantidade positiva. [Gabarito original][camara-g]

### 8. Qual objeto é parte de qual?

O catálogo cria os produtos. Um produto pode aparecer em vários pedidos.
Cada item é criado por um pedido e só existe como parte daquele pedido.

```java
class Pedido {
    private final List<ItemPedido> itens = new ArrayList<>();

    void incluir(Produto produto) {
        itens.add(new ItemPedido(produto));
    }
}

class ItemPedido {
    private final Produto produto;

    ItemPedido(Produto produto) { this.produto = produto; }
}
```

Qual alternativa identifica a relação de composição descrita?

- **A.** `Produto` compõe `Pedido` porque chega como argumento.
- **B.** `ItemPedido` compõe `Pedido` porque cria o pedido.
- **C.** `Pedido` compõe `Produto` porque inclui produtos do catálogo.
- **D.** `Pedido` compõe `ItemPedido` porque cria e mantém seus próprios itens.
- **E.** `ItemPedido` compõe `Produto` porque guarda a referência em um campo `final`.

[Banrisul 2025 · questão 55][banrisul-q]

??? "Ver resposta"

    **D.** Cada `ItemPedido` pertence ao pedido que o cria. O `Produto`
    já existia antes da inclusão e pode continuar no catálogo depois
    que o pedido deixa de existir. O campo `final` só impede trocar a
    referência armazenada no item. [Gabarito original][banrisul-g]

### 9. Onde é escolhida a regra de cálculo?

```java
interface RegraRendimento {
    int calcular(int valor);
}

class RendimentoFixo implements RegraRendimento {
    public int calcular(int valor) { return 10; }
}

class RendimentoPercentual implements RegraRendimento {
    public int calcular(int valor) { return valor / 5; }
}

class Simulador {
    private final RegraRendimento regra;

    Simulador(RegraRendimento regra) { this.regra = regra; }

    int projetar(int valor) { return valor + regra.calcular(valor); }
}
```

Em duas execuções, usam-se as linhas abaixo, uma em cada execução.

```java
new Simulador(new RendimentoFixo()).projetar(100);
new Simulador(new RendimentoPercentual()).projetar(100);
```

Qual alternativa explica como a regra é escolhida?

- **A.** `projetar(...)` escolhe a classe concreta testando o valor recebido.
- **B.** A interface cria uma nova regra para cada chamada.
- **C.** O campo `regra` sempre guarda um `RendimentoFixo`.
- **D.** O cliente escolhe a implementação e entrega o objeto ao construtor.
- **E.** A regra é escolhida por herança, em uma subclasse de `Simulador`.

[IFMT, Edital 101/2022 · questão 35, pp. 19–20][ifmt101-35]

??? "Ver resposta"

    **D.** O construtor recebe a dependência, guarda sua referência e a usa
    por meio de `RegraRendimento`. Isso é fornecer um colaborador pelo
    construtor. As duas execuções dão 110 e 120, respectivamente.
    [Gabarito original][ifmt101-g]

### 10. O cast escolhe qual método executar?

```java
interface Emissor { void emitir(); }
interface Confirmador { void confirmar(); }
interface Canal extends Emissor, Confirmador { }

class EmissorPadrao implements Emissor {
    public void emitir() { System.out.println("PADRÃO"); }
}

class EmissorDaSala extends EmissorPadrao implements Canal {
    @Override
    public void emitir() { System.out.println("SALA"); }

    public void confirmar() { System.out.println("OK"); }
}

// No programa cliente
EmissorPadrao emissor = (EmissorPadrao) new EmissorDaSala();
emissor.emitir();
```

Qual é o resultado?

- **A.** Erro de compilação na declaração de `Canal`.
- **B.** Imprime `PADRÃO`.
- **C.** Imprime `SALA`.
- **D.** Imprime `OK`.
- **E.** O cast lança `ClassCastException`.

[FGV, CGU, aplicada em 2022 · questão 50, tipo 4][cgu-q]

??? "Ver resposta"

    **C.** O objeto continua sendo `EmissorDaSala`. O cast para a
    superclasse é válido e não cria outro objeto. A chamada a `emitir()`
    executa a implementação do objeto efetivo. Já acrescentar
    `emissor.confirmar()` não compilaria, pois o tipo declarado
    `EmissorPadrao` não oferece essa operação. [Gabarito original][cgu-g]

### 11. Em qual chamada aparece a implementação da superclasse?

```java
class Etapa {
    void registrar() { System.out.print("BASE "); }
}

class EtapaValidada extends Etapa {
    @Override
    void registrar() { System.out.print("VALIDADA "); }
}

class EtapaAuditada extends EtapaValidada {
    @Override
    void registrar() {
        super.registrar();
        System.out.print("AUDITADA ");
    }
}

// No programa cliente
Etapa primeira = new EtapaValidada();
Etapa segunda = new EtapaAuditada();
primeira.registrar();
segunda.registrar();
```

Qual sequência aparece na saída?

- **A.** `BASE BASE`
- **B.** `VALIDADA VALIDADA`
- **C.** `VALIDADA AUDITADA`
- **D.** `VALIDADA VALIDADA AUDITADA`
- **E.** `BASE VALIDADA AUDITADA`

[Fundatec, IFC 2026, Linguagens de Programação · questão 49][ifc-49]

??? "Ver resposta"

    **D.** A primeira chamada executa `EtapaValidada.registrar()`. A
    segunda entra em `EtapaAuditada.registrar()`. Ali, `super.registrar()`
    chama a implementação de `EtapaValidada` antes da última impressão.
    [Gabarito original][ifc-g]

### 12. O cliente continua funcionando quando o objeto muda?

O contrato de `emitir()` exige imprimir um aviso e terminar normalmente.
O cliente imprime `PRONTO` após a chamada.

```java
class Alerta {
    void emitir() { System.out.println("Aviso geral"); }
}

class AlertaSonoro extends Alerta {
    @Override
    void emitir() { System.out.println("Campainha"); }
}

// No programa cliente
Alerta alerta = new AlertaSonoro();
alerta.emitir();
System.out.println("PRONTO");
```

Qual afirmação sobre a substituição está correta?

- **A.** A classe derivada fica proibida de sobrescrever `emitir()`.
- **B.** Imprimir outra mensagem, por si só, viola o contrato.
- **C.** O novo objeto mantém o contrato. O cliente imprime `Campainha` e chega a `PRONTO`.
- **D.** O contrato exige que o texto impresso seja idêntico ao de `Alerta`.
- **E.** A versão sobrescrita teria de lançar uma exceção para ser válida.

[FGV, Dataprev 2024 · questão 49, tipo 1][dataprev-q]

??? "Ver resposta"

    **C.** O cliente exige um aviso e a conclusão normal da chamada.
    O texto do aviso pode variar. A banca usa o nome **substituição
    de Liskov** para essa ideia. Se `AlertaSonoro.emitir()` lançasse
    exceção no mesmo cenário, o cliente não chegaria a `PRONTO` e
    a garantia seria quebrada. [Gabarito original][dataprev-g]

### 13. Em que ordem as mensagens aparecem?

No trecho abaixo, o bloco `finally` executa ao sair do `try/catch`, antes
de a exceção relançada chegar ao chamador. Um `catch` de `FalhaDeLeitura`
também captura instâncias de suas subclasses.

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

// No programa cliente
try {
    importar();
} catch (FalhaDeLeitura erro) {
    System.out.print("CLIENTE ");
}
```

Qual sequência é impressa?

- **A.** `LOCAL FECHOU CLIENTE`
- **B.** `LOCAL CLIENTE FECHOU`
- **C.** `FECHOU LOCAL CLIENTE`
- **D.** `LOCAL FECHOU`
- **E.** `FECHOU CLIENTE`

[Fundatec, IFC 2026, Linguagens de Programação · questão 42][ifc-42]

??? "Ver resposta"

    **A.** O `catch` de `importar()` imprime `LOCAL` e relança o mesmo
    objeto. O `finally` imprime `FECHOU` ao sair do método. O tratador
    externo recebe a exceção e imprime `CLIENTE`.
    [Gabarito original][ifc-g]

As próximas questões usam a mesma estratégia de leitura para encontrar
o ponto em que uma execução se desvia da regra e decidir o que testar.

<!-- bloco-didatico: 22.3 | estimativa: 38 min -->

## Onde está o defeito e que teste o revela?

### 14. Qual operação falha na pilha?

Em `ArrayList`, `clear()` remove todos os elementos. `add(indice, valor)`
aceita índices de 0 até `size()`, inclusive. Fora desse intervalo lança
`IndexOutOfBoundsException`. O campo `proximoIndice` da pilha guarda a
posição em que o próximo valor deve entrar.

```java
class Pilha extends ArrayList<Integer> {
    private int proximoIndice = 0;

    void empilhar(int valor) {
        add(proximoIndice, valor);
        proximoIndice++;
    }
}

// No programa cliente
Pilha pilha = new Pilha();
pilha.empilhar(7);
pilha.empilhar(8);
pilha.clear();
pilha.empilhar(9);
System.out.println(pilha);
```

Qual é o resultado observado?

- **A.** Imprime `[7, 8]`.
- **B.** Imprime `[7, 8, 9]`.
- **C.** Imprime `[9]`.
- **D.** Imprime `[]`.
- **E.** Lança uma exceção antes de imprimir.

[IFMT, Edital 101/2022 · questão 36, pp. 20–21][ifmt101-pilha]

??? "Ver resposta"

    **E.** Depois dos dois primeiros valores, `proximoIndice` vale 2.
    `clear()` zera o tamanho da lista. `empilhar(9)` tenta inserir no
    índice 2 de uma lista vazia, cujo único índice permitido para
    inserção é 0. A execução lança `IndexOutOfBoundsException` antes da
    impressão. [Gabarito original][ifmt101-g]

### 15. Onde a regra da pilha fica vulnerável?

Use o código da [questão 14](#14-qual-operacao-falha-na-pilha) e examine o
estado imediatamente após `pilha.clear()`, antes de tentar inserir 9.

- **I.** A chamada a `clear()` é ignorada porque falta sua declaração em `Pilha`.
- **II.** Por herdar de `ArrayList`, a pilha expõe uma operação que altera
  diretamente seu armazenamento.
- **III.** O próximo índice de inserção fica incompatível com o tamanho da lista.

Quais afirmações estão corretas?

- **A.** I, II e III.
- **B.** I e II.
- **C.** II e III.
- **D.** I e III.
- **E.** Nenhuma afirmação.

[IFMT, Edital 101/2022 · questão 37, pp. 20–21][ifmt101-pilha]

Agora compare com esta versão. Nela, o índice de inserção é administrado
pela própria lista.

```java
class PilhaPorComposicao {
    private final List<Integer> valores = new ArrayList<>();

    void empilhar(int valor) { valores.add(valor); }
    void esvaziar() { valores.clear(); }
    int tamanho() { return valores.size(); }
}

// No mesmo cliente, após trocar o tipo e o construtor da variável
PilhaPorComposicao pilha = new PilhaPorComposicao();
pilha.empilhar(7);
pilha.empilhar(8);
pilha.clear();  // Troque por esvaziar() no segundo experimento.
pilha.empilhar(9);
System.out.println(pilha.tamanho());
```

A linha com `clear()` compila? Após substituí-la por `esvaziar()`,
qual tamanho é impresso?

??? "Ver resposta"

    **C.** O `clear()` herdado executa e põe a lista no tamanho 0.
    A próxima posição de inserção continua em 2. A herança acopla
    a pilha a operações públicas da lista que podem quebrar sua regra.
    [Gabarito original][ifmt101-g]

    Na segunda versão, `pilha.clear()` não compila porque
    `PilhaPorComposicao` só expõe suas próprias operações. Depois de
    trocar por `esvaziar()`, o tamanho impresso é **1**. A lista privada
    recebe apenas o valor 9 depois de ser esvaziada.

### 16. O que o teste de saque verifica?

A asserção `assertThrows` passa quando a operação executada lança uma
exceção do tipo indicado. A operação está dentro de `() -> ...` para que
o JUnit a execute durante a asserção.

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

// No teste JUnit
Conta conta = new Conta(120);
conta.sacar(50);
assertEquals(70, conta.saldoAtual());
assertThrows(IllegalArgumentException.class, () -> conta.sacar(90));
```

Qual alternativa descreve o teste?

- **A.** Ele já verifica que saques negativos são recusados.
- **B.** Ele observa apenas a exceção.
- **C.** Ele verifica o saldo após um saque aceito e a exceção para saldo insuficiente.
- **D.** Ele falha porque 90 é menor que o saldo inicial.
- **E.** Ele já verifica, com uma asserção, que o saldo continua em 70 após a recusa.

[Fundatec, IFC 2026, Linguagens de Programação · questão 51][ifc-51]

Uma sugestão de IA troca o corpo do método por este trecho.

```java
boolean semSaldo = valor > saldo;
saldo -= valor;
if (semSaldo) {
    throw new IllegalArgumentException("Saldo insuficiente");
}
```

Que asserção, adicionada depois de `assertThrows`, passa no código
correto e falha na sugestão? Qual saldo a sugestão deixaria?

??? "Ver resposta"

    **C.** O primeiro saque deixa 70. O segundo pede 90 e lança a exceção.
    `assertThrows` verifica o lançamento. Para verificar também o estado
    preservado, acrescente `assertEquals(70, conta.saldoAtual());` depois
    dele. Na sugestão, o saldo chega a **−20** antes da exceção, embora as
    duas asserções originais passem. [Gabarito original][ifc-g]

### 17. Qual trecho prepara, executa e confere o teste?

Considere o padrão de teste **Arrange, Act, Assert** e as linhas abaixo.
A classe `Conta` é a mesma da [questão 16](#16-o-que-o-teste-de-saque-verifica).

```java
Conta conta = new Conta(80);          // linha 1
conta.sacar(30);                      // linha 2
assertEquals(50, conta.saldoAtual()); // linha 3
```

Qual opção indica as linhas de **Arrange**, **Act** e **Assert**, nessa ordem?

- **A.** 2, 1, 3.
- **B.** 1, 2, 3.
- **C.** 1, 3, 2.
- **D.** 3, 2, 1.
- **E.** 2, 3, 1.

[FGV, IBGE 2016, Web/Mobile · questão 47, tipo 1][ibge-q]

??? "Ver resposta"

    **B.** A linha 1 prepara a conta com 80. A linha 2 executa a operação
    sob teste. A linha 3 confere o resultado esperado. A consulta
    `saldoAtual()` fornece à asserção o valor produzido pela execução.
    [Gabarito original][ibge-g]

### 18. Que comportamento ficou sem verificação?

Antes, o frete comum custava 8. O requisito novo acrescentou frete expresso
de 20 e preservou o preço do frete comum. Considere o código após a mudança.

```java
int frete(boolean expresso) {
    if (expresso) {
        return 20;
    }
    return 10;
}

// Único teste da versão nova
assertEquals(20, frete(true));
```

Julgue **Certo** ou **Errado**. O teste mostrado basta para verificar
que a alteração preservou o frete comum. Qual chamada e resultado
esperado permitem conferir a regra anterior?

[Cebraspe, PCDF, Edital 2024 · item 65][pcdf]

??? "Ver resposta"

    **Errado.** O teste mostrado passa porque só consulta o frete
    expresso. A asserção `assertEquals(8, frete(false));` verifica o
    comportamento anterior e falha na versão nova, que devolve 10.
    Essa é a finalidade do teste de regressão.
    [Item original e justificativa][pcdf]

### 19. Qual mudança preserva o resultado?

O código atual cobra 10 unidades de entrega quando o subtotal é menor
que 100. A partir de 100, a entrega é gratuita.

```java
// Código atual
int totalComEntrega(int subtotal) {
    return subtotal + (subtotal < 100 ? 10 : 0);
}
```

```java
// Proposta A
int totalComEntrega(int subtotal) {
    return subtotal + calcularEntrega(subtotal);
}

int calcularEntrega(int subtotal) {
    return subtotal < 100 ? 10 : 0;
}
```

```java
// Proposta B
int totalComEntrega(int subtotal) {
    return subtotal + (subtotal <= 100 ? 10 : 0);
}
```

Julgue **Certo** ou **Errado**. As duas propostas são refatorações que
preservam o comportamento. Compare os três resultados para `subtotal = 100`.

[Cebraspe, SLU-DF 2019 · item 100][slu]

??? "Ver resposta"

    **Errado.** No código atual e em A, `subtotal = 100` produz **100**.
    A extrai o cálculo e mantém a condição e os valores. B produz **110**
    porque passa a cobrar exatamente no limite. Alterar o resultado para
    essa entrada é uma mudança de comportamento.
    [Item original e justificativa][slu]

### 20. Qual edição elimina a duplicação e preserva as mensagens?

No sistema de oficinas, os dois canais usam a mesma regra de lotação e
devolvem confirmações diferentes. O objetivo é manter a regra em um só
lugar sem alterar as mensagens dos canais.

```java
String confirmarPresencial(int vagas) {
    if (vagas <= 0) {
        return "Lotado";
    }
    return "Presencial";
}

String confirmarRemota(int vagas) {
    if (vagas <= 0) {
        return "Lotado";
    }
    return "Remota";
}
```

Qual edição atende aos dois critérios?

- **A.** Trocar `vagas <= 0` por `vagas == 0` nos dois métodos.
- **B.** Extrair `boolean estaLotada(int vagas) { return vagas <= 0; }` e usar a condição nos dois métodos.
- **C.** Fazer `confirmarRemota` delegar toda a resposta a `confirmarPresencial`.
- **D.** Remover a verificação de lotação do canal remoto.
- **E.** Manter as duas verificações em seus métodos e fazer ambas retornarem `"Confirmado"` quando há vaga.

Indique também as respostas dos dois canais na proposta escolhida para
`vagas = -1`, `vagas = 0` e `vagas = 2`.

[Instituto AOCP, IFCE 2026 · questão 27, tipo 03][ifce-q]

??? "Ver resposta"

    **B.** A operação extraída concentra o critério sem mudar as mensagens.

    | Vagas | Presencial | Remota |
    | --- | --- | --- |
    | -1 | `Lotado` | `Lotado` |
    | 0 | `Lotado` | `Lotado` |
    | 2 | `Presencial` | `Remota` |

    A opção A deixaria passar um valor negativo. A delegação de toda a
    resposta ao método presencial (C) apagaria a diferença entre os canais
    quando há vagas. A questão original também propõe tratar a duplicação
    e as responsabilidades no código.
    [Caderno original, p. 9][ifce-q]

<!-- Condução em 90 min: 85 min nas três seções e 5 min de síntese. Pedir
registro individual antes da correção. Dar mais tempo às questões 7, 14–16
e 20. Em 14 e 15, usar uma tabela com tamanho da lista e próximo índice. Em 16,
comparar o que as duas asserções originais observam e o que a nova revela. -->

!!! synthesis "Síntese"

    - Conte os objetos e siga as referências antes de prever o estado final.
    - Use o contrato para decidir se outra implementação serve ao mesmo cliente.
    - Uma boa justificativa localiza a regra no código ou apresenta um caso em
      que duas soluções produzem resultados diferentes.

## Materiais relacionados

- [Aula 03 — Objetos, referências e identidade](aula-03-objetos-referencias-e-identidade.md)
- [Aula 13 — Como saber se ainda funciona?](aula-13-como-saber-se-ainda-funciona.md)
- [Aula 18 — Compartilhando regras sem perder os contratos](aula-18-compartilhando-regras-sem-perder-os-contratos.md)
- [Aula 20 — Entendendo a estrutura de um jogo orientado a objetos](aula-20-entendendo-a-estrutura-de-um-jogo.md)
- [Aula 21 — Quando uma operação não pode continuar](aula-21-quando-uma-operacao-nao-pode-continuar.md)
- [Laboratório 22 — Finalizando seu jogo](laboratorio-22-finalizando-seu-jogo.md)

[banrisul-q]: https://cdn.cebraspe.org.br/concursos/banrisul_25/arquivos/077_BANRISUL_002_01.pdf#page=4
[banrisul-g]: https://cdn.cebraspe.org.br/concursos/banrisul_25/arquivos/Gab_Definitivo_077_BANRISUL_002_01.pdf
[ifrs-q]: https://ifrs.edu.br/wp-content/uploads/2017/08/Inform%C3%A1tica-Banco-de-Dados-e-Prog.-Web-No-Gabarito.pdf#page=15
[ifrs-g]: https://ifrs.edu.br/wp-content/uploads/2017/08/retificado-gabarito_definitivo_-_edital_nx_19.pdf#page=24
[compesa-q]: https://conhecimento.fgv.br/sites/default/files/concursos/nivel_superior_-_analista_de_gestao_-_analista_de_tecnologia_da_informacao_-_tipo01.pdf#page=9
[compesa-g]: https://conhecimento.fgv.br/sites/default/files/concursos/compesa_gabarito_definitivo_0.pdf#page=11
[ifmt02-46]: https://processoseletivo.ifmt.edu.br/media/filer_public/0e/0d/0e0d750e-eba7-484c-be7c-6d28c2a3b2ac/prova_completa_-informatica_-_versao_9_26-04_-_copia.pdf#page=23
[ifmt02-50]: https://processoseletivo.ifmt.edu.br/media/filer_public/0e/0d/0e0d750e-eba7-484c-be7c-6d28c2a3b2ac/prova_completa_-informatica_-_versao_9_26-04_-_copia.pdf#page=27
[ifmt02-g]: https://processoseletivo.ifmt.edu.br/media/filer_public/78/51/785110b0-6c98-485b-bd93-8f82adede351/edital_2023002cpebttgabarito_definitivo_07062023_1.pdf
[camara-q]: https://conhecimento.fgv.br/sites/default/files/concursos/cns103-analista-legislativo-informatica-legislativacns103-tipo-3-tarde.pdf#page=4
[camara-g]: https://conhecimento.fgv.br/sites/default/files/concursos/camara-dos-deputados-gabaritos-definitivo-para-publicacao-edital-1-tarde.pdf#page=3
[ifmt101-35]: https://processoseletivo.ifmt.edu.br/media/filer_public/fd/9c/fd9c141d-1842-41c4-b021-816fa4b54f27/informatica_v05_agr_v06.pdf#page=19
[ifmt101-pilha]: https://processoseletivo.ifmt.edu.br/media/filer_public/fd/9c/fd9c141d-1842-41c4-b021-816fa4b54f27/informatica_v05_agr_v06.pdf#page=20
[ifmt101-g]: https://processoseletivo.ifmt.edu.br/media/filer_public/37/5e/375ebec4-a351-4223-8860-a0b9c7720013/edital_2022101cpebttgabarito_definitivo_16022023.pdf#page=7
[cgu-q]: https://conhecimento.fgv.br/sites/default/files/concursos/cgu_2021_auditor_federal_de_financas_e_controle_-_area_tecnologia_da_informacaoaffc-ti_tipo_4_tarde.pdf#page=16
[cgu-g]: https://conhecimento.fgv.br/sites/default/files/concursos/cgu2021_gabarito_definitivo_retificado_20.04.2022.pdf#page=32
[ifc-42]: https://arquivos.qconcursos.com/prova/arquivo_prova/150517/fundatec-2026-ifc-sc-professor-ebtt-informatica-linguagens-de-programacao-prova.pdf#page=20
[ifc-49]: https://arquivos.qconcursos.com/prova/arquivo_prova/150517/fundatec-2026-ifc-sc-professor-ebtt-informatica-linguagens-de-programacao-prova.pdf#page=24
[ifc-51]: https://arquivos.qconcursos.com/prova/arquivo_prova/150517/fundatec-2026-ifc-sc-professor-ebtt-informatica-linguagens-de-programacao-prova.pdf#page=26
[ifc-g]: https://arquivos.qconcursos.com/prova/arquivo_gabarito/150455/fundatec-2026-ifc-sc-professor-ebtt-filosofia-gabarito.pdf#page=167
[dataprev-q]: https://conhecimento.fgv.br/sites/default/files/concursos/ati-desenvolvimento-de-software-cns003-tipo-01.pdf#page=11
[dataprev-g]: https://conhecimento.fgv.br/sites/default/files/concursos/dataprev_gabarito_definitivo-1.pdf#page=5
[ibge-q]: https://conhecimento.fgv.br/sites/default/files/concursos/ibge/Prova120416ibge_-_IBGE_Analista_-_Analise_de_Sistemas_-_Desenvolvimento_de_Aplicacoes_-_WEB_Mobile_%28AN-WEB%29_Tipo_1.pdf#page=10
[ibge-g]: https://conhecimento.fgv.br/sites/default/files/concursos/ibge/ibge_analista_gabarito_definitivo_retificado16.05.pdf
[pcdf]: https://cdn.cebraspe.org.br/concursos/PC_DF_24_ADM/arquivos/021_PCDF_002_01.PDF#page=2
[slu]: https://cdn.cebraspe.org.br/concursos/slu_df_19/arquivos/17_449_sludf_017_00_com_just.pdf#page=5
[ifce-q]: https://arquivos.qconcursos.com/prova/arquivo_prova/156368/instituto-aocp-2026-if-ce-analista-de-tecnologia-da-informacao-arquitetura-e-desenvolvimento-de-sistemas-prova.pdf#page=9
