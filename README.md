# Identificação

* Nome: 
* Email (@ccc): 
* Matrícula: 

# Prova Prática 5

## O template

> O código java estará (ou você terá que colocar) no diretório **/src/main/java/**

> Não mude nenhuma assinatura de método, nome de classe ou localização dos arquivos. Mas você pode/deve criar outros métodos e classes, desde que passem nos testes.

### Compilando

Execute o comando abaixo a partir da raiz do repositório:

```bash
javac src/main/java/*.java
```

### Executando os testes públicos

Depois de compilar, execute:

```bash
java -ea -cp src/main/java AssertsPVCheck
```

> A opção `-ea` habilita os `asserts` usados nos testes.

## A Prova

### fixTree (5.0)

Implemente o método `fixTree(Node node)`, na classe `BST`, que recebe a referência para a raiz de uma árvore que está desbalanceada e conserta o problema, aplicando a rotação necessária.

Você pode assumir que a árvore está desbalanceada e tem apenas 3 elementos. Basta identificar o caso e aplicar a rotação ou rotações necessárias.

**Importante: não há testes disponíveis para esta questão.**

### PV check (5.0)

Implementar o método `check` da classe `PVTree` que retorna em qual caso cairia se fosse adicionado o número passado como parâmetro em uma PV.

A implementação base já contem o esquema de cores do nó. O atributo `isRed` do nó determina se ele é vermelho ou não. Se não for vermelho (isRed == false), ele é preto.

Seu código recebe o valor que iria ser adicionado em uma PV válida. Você só precisa checar qual caso seria o da adição e retornar o número que identifica o caso (1, 2, 3, 4 ou 5).

Veja os testes para ter clareza da definição. Pode considerar que não há elementos repetidos. Lembre-se que `null` é preto.

## Entregando a prova

> Passo 0. Modifique o arquivo README. Coloque seu nome, email @ccc e matrícula nos lugares indicados. Se você não fizer isso, não considero que sua prova foi assinada e, portanto, não vou corrigir. Não mude a formatação da linha. Apenas inclua seus dados.

> Passo 1. Certifique-se **NO TERMINAL** de que sua solução compila e passa nos testes. Isso deve ser feito com os comandos `javac` e `java -ea` descritos acima.

> Passo 2. Submeta sua solução para o repositório

  * `git pull`
  * `git commit -m "entregando a prova"`
  * `git push origin main`

## Importante

* A correção da prova não é automática. Os testes que são executados quando você faz push são apenas testes de sanidade.

* Vou considerar sempre a última submissão antes do deadline final. 

* A nota será dada pelos testes no servidor e depois da correção que eu efetuar. Sempre tento corrigir o mais rápido possível. Portanto, tenha paciência.

* A nota será calculada a partir dos testes e análise manual do código. Essa análise manual vai considerar se a solução é eficiente, se não tem loops desnecessários etc.

* Só serão corrigidas as provas dos alunos que assinaram a lista de presença física no laboratório.
