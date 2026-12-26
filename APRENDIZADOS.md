### 2026-11-24 · Semana 04 · Referências e aliasing

* Conceito: `cards\\\\\\\[0] = a1` não copia o objeto, copia o endereço. a1 e cards\[0] apontam para o mesmo flashcard.
* Erro que cometi: achei que a1 e a2 não estavam no array e repeti o mesmo bloco de impressão 3 vezes. No exercício da Conta, calculei duas contas (70 e 150) onde só existia uma (120 e 120).
* Como corrigi: rastreei linha por linha os papéis (variáveis) e a casa (objeto), e apaguei os blocos duplicados.
* Analogia: é como apontar o dedo para o LEGO do meu amigo. Toda ordem que eu recebo, executo no LEGO dele, porque sigo o meu dedo.
* Trecho marcante:

```java
  cards\\\\\\\[0] = a1;   // mesmo objeto, dois nomes
  cards\\\\\\\[1] = a2;
  ```

* Commit: https://github.com/MarceloJr-developer/jornada-dev-junior/tree/main/src/semana04/bloco04-objetos
* Potencial de post: 3

### 2026-11-24 · Semana 04 · null em array de objetos

* Conceito: posição vazia num array de objetos guarda null.
* Erro que cometi: propus try/catch para um NullPointerException previsível.
* Como corrigi: checar antes de usar, com o \&\& de curto-circuito (se o lado esquerdo é false, o direito nem é avaliado).
* Trecho marcante:

```java
  if (cards\\\\\\\[i] != null \\\\\\\&\\\\\\\& cards\\\\\\\[i].estaDominado()) {
      contador++;
  }
  ```

* Commit: https://github.com/MarceloJr-developer/jornada-dev-junior/tree/main/src/semana04/bloco04-objetos
* Potencial de post: 2

### 2026-11-26 · Semana 04 · Tipo antes do nome cria uma variável nova

* \- Conceito: `Produto\\\\\\\[] produtos = new Produto\\\\\\\[capacidade];` dentro do construtor cria uma variável LOCAL com o mesmo nome do atributo. O array vai para ela e morre no fim do construtor; o atributo continua null.
* \- Erro que cometi: no mini-projeto de estoque, o primeiro `adicionar` quebrou com NullPointerException ("this.produtos is null").
* \- Como corrigi: li o stack trace — quebrou no `adicionar`, mas a causa estava no construtor, onde o atributo deveria ter recebido o array. Passei o array para o atributo com `this.produtos = produtos;` (dá para fazer numa linha só: `this.produtos = new Produto\\\\\\\[capacidade];`).
* \- Aprendi também: a classe de domínio devolve o dado (`int contarParaRepor()`); quem chama decide como mostrar ("Produtos para repor: " fica no Main).
* \- Trecho marcante:
* &#x20; ```java
* &#x20; public Estoque(int capacidade) {
* &#x20;     Produto\[] produtos = new Produto\[capacidade]; // variável nova, local
* &#x20;     this.produtos = produtos;                     // agora o atributo recebe o array
* &#x20; }
* &#x20; ```
* \- Commit: https://github.com/MarceloJr-developer/jornada-dev-junior/tree/main/src/semana04/projeto
* \- Potencial de post: 3


* \### 2026-12-15 · Semana 07 · Polimorfismo: um laço só para vários tipos
* \- Conceito: Espresso, Cappuccino e Combo são filhos de ItemCardapio (classe abstrata). O Pedido guarda tudo como ItemCardapio e chama preco() num laço só; cada objeto calcula o preço do seu jeito. O javac olha o tipo da variável; a JVM roda a versão do objeto.
* \- Erro que cometi: o construtor do Pedido recebia o array de fora (Pedido(ItemCardapio\[] itens)). Quem criou o array continuava com o endereço e podia apagar itens do pedido sem chamar nenhum método dele (itens\[0] = null quebrava o valorTotal com NullPointerException). Primeiro contornei no main; depois corrigi na classe.
* \- Como corrigi: o Pedido recebe a capacidade e cria o próprio array. Encapsulamento é a classe garantir as próprias regras, sem depender de quem usa.
* \- Trecho marcante:
* &#x20; ```java
* &#x20; public Pedido(int capacidade) {
* &#x20;     this.itens = new ItemCardapio\[capacidade];
* &#x20; }
* 
* &#x20; public int valorTotal() {
* &#x20;     int total = 0;
* &#x20;     for (int i = 0; i < contador; i++) {
* &#x20;         total = total + itens\[i].preco(); // cada item calcula do seu jeito
* &#x20;     }
* &#x20;     return total;
* &#x20; }
* &#x20; ```
* \- Commit: https://github.com/MarceloJr-developer/jornada-dev-junior/tree/main/src/semana07/projeto
* \- Potencial de post: 3
* 

24/12/2026 · Semana 08 · Bloco 7: mini-projeto lista de presença do culto

Conceito: equals e hashCode por uma chave normalizada (o nome sem espaços nas pontas e em minúsculas). Assim, o contains reconhece a mesma pessoa digitada de jeitos diferentes, como "Ana Paula" e "  ana paula ".

Erros que cometi:

o contarComInicial comparava 'A' com 'a' (deu 0) e, numa versão com dois if, contava em dobro os nomes que começam com número;
o relatório deixava uma vírgula sobrando no fim;
numa correção, criei o Membro antes de testar o nome vazio, e o registrar("   ") estourava com IllegalArgumentException.

Como corrigi:

Character.toLowerCase nos dois lados, com um if só;
a vírgula vem antes de cada nome, menos do primeiro, com um boolean primeiro;
o new Membro passou a vir depois do teste do nome vazio.
java
boolean primeiro = true;
for (Membro m : membros) {
    if (!primeiro) {
        sb.append(", ");
    }
    sb.append(m.getNome());
    primeiro = false;
}

Commit: https://github.com/MarceloJr-developer/jornada-dev-junior/commit/465f748

Potencial de post: 3 (problema real da igreja: a mesma pessoa registrada duas vezes)

26/12/2026 · Semana 08 · Bloco 8: mini-projeto vendas do dia da cafeteria

Conceito: escolher a coleção pelo que ela garante. Usei um LinkedHashMap (café → xícaras), que mantém a ordem da primeira venda, e um HashSet de clientes, que não aceita repetidos. Para somar num Map: put(chave, getOrDefault(chave, 0) + quantidade).

Erros que cometi:

misturei contar (+ 1) com somar (+ quantidade): o put substituía a venda anterior, e eu compensei com +1 e -1 em três lugares até o número bater com a tabela;
o clientesUnicos() contava os cafés, e não os clientes;
testei null com cliente.equals(null), que estoura com NullPointerException.

Como corrigi: a soma em uma linha com getOrDefault, return clientes.size(), cliente == null e um método private padronizar(texto) usado em todos os lugares. Também acrescentei testes fora da tabela: uma venda só, o mesmo café com maiúscula diferente e um cliente null.

java
cafe = padronizar(cafe);
cliente = padronizar(cliente);

quantidade = quantidade + cafes.getOrDefault(cafe, 0);
clientes.add(cliente);
cafes.put(cafe, quantidade);

Commit: https://github.com/MarceloJr-developer/jornada-dev-junior/commit/7f3d749

Potencial de post: 3 (o código que batia com a tabela por coincidência)

