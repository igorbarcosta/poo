# Exemplos para o seu jogo

Escolha um comportamento que você deseja acrescentar ao seu projeto. As seis
demonstrações são independentes e usam a mesma engine e os controles da base.

**[Baixar a base com os exemplos — ZIP](base-jogo-poo.zip)**

Se você já desenvolveu seu jogo, extraia esse ZIP em **outra pasta para
consulta**. Preserve seu projeto atual. Abra a raiz `meu-jogo` no VS Code,
aguarde a importação Java e selecione uma das opções abaixo em
**Executar e Depurar → F5**.

| Para experimentar… | Selecione… | Guia incluído no ZIP |
| --- | --- | --- |
| [Mundo maior que a tela](#mapa-e-camera) | Exemplo — Mapa e câmera | `exemplo-mapa/README.md` |
| [Mudança de ambiente](#salas-conectadas) | Exemplo — Salas conectadas | `exemplo-salas/README.md` |
| [Uma passagem que exige um item](#chave-e-porta) | Exemplo — Chave e porta | `exemplo-chave-porta/README.md` |
| [Movimento autônomo](#inimigo-em-patrulha) | Exemplo — Inimigo em patrulha | `exemplo-patrulha/README.md` |
| [Imagem PNG com transparência](#imagem-png-com-transparencia) | Exemplo — Imagem PNG | `exemplo-imagem/README.md` |
| [Movimento entre inimigos](#inimigos-sem-sobreposicao) | Exemplo — Inimigos sem sobreposição | `exemplo-inimigos/README.md` |

Setas ou WASD movem, R reinicia, Esc fecha e F11 alterna tela cheia. Enter
interage nas salas e na porta e alterna o visual no exemplo de PNG. Encerre
a execução anterior antes de abrir outro exemplo. O [Laboratório 19](../../aulas/laboratorio-19-iniciando-seu-jogo.md)
apresenta a preparação do ambiente e a execução da base.

## Mapa e câmera

![Jogador em um mundo maior que a tela, com marco B e posições de mundo e câmera no painel.](../../assets/exemplos-jogos/mapa.png)

O mundo mede **2400 × 1600**, com três marcos visuais. Caminhe para a direita
e para cima: a câmera começa a acompanhar o jogador, enquanto o painel e os
controles permanecem fixos. Nas bordas do mundo, a câmera para.

O painel mostra a posição do jogador **no mundo** e a origem da câmera.
A faixa visível do mapa mede 960 × 490; o restante da tela é reservado aos
painéis. Os marcos servem para observar o deslocamento; não bloqueiam movimento.

Para localizar o comportamento, acompanhe `JogoMapa.atualizar`, `Mundo.mover`
e `Camera.acompanhar`. Em `desenhar`, compare a conversão usada nos objetos
do mundo com as coordenadas fixas do painel.

Ao adaptar, preserve as posições do seu modelo no mundo e faça a conversão
apenas no desenho. Colisões continuam usando as posições do mundo. O guia
identifica as dependências entre `Mundo`, `Jogador` e `Camera`; não é preciso
alterar a engine ou aumentar a janela.

## Salas conectadas

![Primeira sala com a luz ligada depois de visitar a segunda sala e retornar.](../../assets/exemplos-jogos/salas.png)

Na primeira sala, vá até o interruptor central e pressione Enter. Depois,
vá até a porta azul à direita e use Enter para entrar na segunda sala.
Sua luz é independente. Volte pela porta à esquerda e confira que a primeira
sala manteve seu estado.

`Partida` mantém duas instâncias de `Sala`. A transição troca a referência da
sala atual e reposiciona o mesmo jogador, sem recriar o ambiente visitado.
O ponto de chegada fica afastado da porta.

Esse comportamento ajuda a organizar fases, cômodos e áreas de exploração.
Ao adaptar, defina o destino de cada passagem, a posição de chegada e quais
informações devem persistir quando um ambiente sai da tela.

## Chave e porta

![Jogador depois de atravessar a porta aberta; o painel informa que a chave foi consumida.](../../assets/exemplos-jogos/chave-porta.png)

Uma parede divide a área. Primeiro, tente passar ou abrir a porta sem a chave.
Depois, encoste na chave laranja, vá até a porta e pressione Enter. A chave
é consumida, a passagem fica livre e as partes fixas da parede continuam
bloqueando o movimento. R restaura o estado inicial.

`Chave` controla sua disponibilidade, `Jogador` guarda a posse do item e
`Porta` decide se pode abrir. `Partida` coordena movimento, coleta e proximidade.
O modelo verifica a travessia de uma parede vertical específica; não é um
sistema completo de física. Há uma única chave, sem inventário geral.

Você pode aproveitar só a colaboração de posse e consumo, adaptando-a ao
inventário do seu jogo. O guia também indica como preservar o bloqueio caso
você use a parede deste exemplo.

## Inimigo em patrulha

![Jogador ciano e inimigo laranja em um trecho de patrulha, com direção e contato no painel.](../../assets/exemplos-jogos/patrulha.png)

Sem pressionar teclas, observe o inimigo laranja caminhar entre dois limites
e inverter a direção. Mova o jogador até sua trajetória: o painel indica
contato, sem causar dano. Assim, é possível observar o movimento autônomo
sem misturá-lo a outras regras.

`Inimigo.atualizar` recebe apenas o tempo decorrido. `Partida.atualizar`
atualiza jogador e inimigo; a apresentação consulta os estados para desenhar.
O inimigo não precisa conhecer teclado ou janela.

Para adaptar só a patrulha, a classe `Inimigo` pode ser usada sem as outras
classes do modelo. Configure limites e velocidade e encaminhe a atualização
no ciclo do seu jogo. Perseguição e dano são evoluções separadas.

## Imagem PNG com transparência

![Cajado com esfera azul sobre fundo quadriculado que aparece pelos recortes transparentes.](../../assets/exemplos-jogos/imagem.png)

Mova o cajado sobre o quadriculado. O fundo aparece nos recortes do PNG e o
brilho branco continua visível. Pressione Enter para alternar entre o cajado
e um retângulo da mesma altura e largura. As duas versões ocupam a mesma
posição quando você troca o visual.

### Troque o desenho de um objeto do seu jogo

1. Na pasta `exemplo-imagem` do ZIP, pegue
   `src/main/resources/imagens/cajado.png`. Coloque esse arquivo em
   `src/main/resources/imagens/` **do seu jogo**.
2. Abra `JogoImagem.java` no exemplo e encontre a chamada a `tela.imagem`
   em `desenhar`. No `desenhar` do seu jogo, localize a chamada que pinta
   o objeto que você quer trocar.
3. Passe a posição do seu objeto e as dimensões visuais à chamada de
   imagem. Por exemplo, se você quer trocar o retângulo do jogador da base,
   substitua a chamada a `tela.retangulo` desse jogador por:

    ```java
    tela.imagem("imagens/cajado.png", jogador.getX(), jogador.getY(), 36, 104);
    ```

O caminho `imagens/cajado.png` parte de `src/main/resources`. A posição deve
indicar o **canto inferior esquerdo** do desenho. Os últimos dois valores
são a largura e a altura na tela. Para reduzir pela metade, use `18` e `52`.
A área de colisão vem das dimensões que o modelo já usa.

??? tip "Se `tela.imagem` ainda não aparece no seu projeto"

    Abra a pasta `engine` do ZIP atualizado. Incorpore ao seu projeto os
    arquivos abaixo, preservando as alterações que você já fez neles.

    - `src/main/java/br/edu/ifpb/jogos/base/Tela.java` declara `imagem`.
    - `src/main/java/br/edu/ifpb/jogos/desktop/TelaLibGdx.java` carrega e
      desenha a imagem.

    Salve e volte a executar o seu jogo para compilar com a engine atualizada.

Para conferir, mova o objeto sobre uma área de outra cor. Você deve ver o
fundo pelas partes vazadas. O brilho branco da esfera deve aparecer junto
com a imagem.

## Inimigos sem sobreposição

![Quatro inimigos laranja numerados se aproximam do jogador ciano e permanecem separados.](../../assets/exemplos-jogos/inimigos.png)

Espere os quatro inimigos se aproximarem do jogador. Os contornos mostram
quando os retângulos encostam. Mova o jogador para cima ou para baixo e
observe os inimigos que conseguem avançar pelo eixo livre.

### Confira o destino antes de mover o inimigo

No ZIP, abra `exemplo-inimigos` e localize `Inimigo.java` no pacote `modelo`.
Os métodos `tentarMover` e `sobrepoe` são o trecho que você pode adaptar à
sua classe de inimigo. No exemplo, `x` e `y` guardam o canto inferior
esquerdo, `TAMANHO` vale `44` e todos os inimigos são quadrados.

```java
boolean tentarMover(double dx, double dy, List<Inimigo> inimigos) {
    double novoX = x + dx;
    double novoY = y + dy;
    for (Inimigo outro : inimigos) {
        if (outro != this && outro.sobrepoe(novoX, novoY)) {
            return false;
        }
    }
    x = novoX;
    y = novoY;
    return true;
}

private boolean sobrepoe(double outroX, double outroY) {
    return x < outroX + TAMANHO && x + TAMANHO > outroX
            && y < outroY + TAMANHO && y + TAMANHO > outroY;
}
```

`novoX` e `novoY` são a posição proposta. A comparação ignora o próprio
inimigo (`outro != this`) e consulta as posições atuais dos demais. O
`return false` encerra a tentativa antes de mudar `x` e `y`. Os sinais `<`
e `>` permitem encostar as bordas.

### Encaixe a checagem na sua atualização

1. Na classe que coordena sua partida, passe a lista de inimigos ao método
   que move cada um. Veja o laço em `Partida.atualizar` no exemplo. Atualize
   um inimigo por vez, usando a posição já confirmada dos anteriores.
2. No método de movimento do seu inimigo, calcule `dx` e `dy` como já faz.
   No ponto em que você gravaria `x` e `y`, tente os deslocamentos em cada
   eixo. O exemplo faz isso no fim de `Inimigo.aproximar`.

    ```java
    tentarMover(dx, 0, inimigos);
    tentarMover(0, dy, inimigos);
    ```

3. Ajuste o trecho aos campos da sua classe e importe `java.util.List`.
   Se os inimigos têm tamanhos diferentes, compare a largura e a altura
   reais dos dois retângulos. Crie os inimigos em posições livres e use
   deslocamentos curtos por atualização.

Para conferir, faça dois inimigos se aproximarem. Eles devem conseguir
encostar as bordas. Depois, faça um deles tentar um movimento diagonal
com um dos eixos bloqueado. Ele ainda pode avançar pelo eixo livre.

## Localizar, testar e reaproveitar

Cada pasta possui `Iniciar...`, `Jogo...`, testes e um README. Procure as
regras em `modelo/` quando o exemplo tiver esse pacote.
O arquivo `EXEMPLOS.md`, na raiz do ZIP, reúne os atalhos e um roteiro comum:

1. Execute e siga as observações do guia do exemplo escolhido.
2. Siga uma chamada da entrada até a alteração de estado ou acompanhe o
   caminho que desenha esse estado.
3. Localize os testes e confira o comportamento sem abrir a janela.
4. Leia as classes necessárias e adapte a colaboração ao seu modelo.
5. Integre atualização, desenho e reinício e verifique o resultado.

Se copiar classes para `src/main/java/meujogo/`, ajuste `package` e imports.
Se seu projeto já tem um jogador ou inventário, aproveite esses objetos.
Mantenha a pasta e as configurações do seu projeto e incorpore a mudança
descrita no guia do exemplo escolhido.

Para executar os testes, use **Terminal → Executar Tarefa → Verificar todos
os jogos e exemplos**. O README também apresenta comandos por exemplo.
As dependências e a configuração de JUnit já fazem parte da base.

O [Megamania](../../aulas/aula-20-entendendo-a-estrutura-de-um-jogo.md)
continua disponível para investigar uma aplicação com mais colaborações.
