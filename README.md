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
java -ea -cp src/main/java AssertsFixTree
```

> A opção `-ea` habilita os `asserts` usados nos testes.

## A Prova

### fixTree (5.0)

Implemente o método `fixTree(Node node)`, na classe `BST`, que recebe a referência para a raiz de uma árvore que está desbalanceada e conserta o problema, aplicando a rotação necessária.

Você pode assumir que a árvore está desbalanceada e tem apenas 3 elementos. Basta identificar o caso e aplicar a rotação ou rotações necessárias.

### PV check (5.0)

Implementar o método `check` da classe `PVTree` que retorna em qual caso cairia se fosse adicionado o número passado como parâmetro em uma PV.

A implementação base já contem o esquema de cores do nó. O atributo `isRed` do nó determina se ele é vermelho ou não. Se não for vermelho (isRed == false), ele é preto.

Seu código recebe o valor que iria ser adicionado em uma PV válida. Você só precisa checar qual caso seria o da adição e retornar o número que identifica o caso (1, 2, 3, 4 ou 5).

Veja os testes para ter clareza da definição. Pode considerar que não há elementos repetidos. Lembre-se que `null` é preto.

## Entregando a prova

> ⚠️ **Importante:** Todos os comandos abaixo devem ser executados no **diretório pai** do projeto, ou seja, no diretório que **contém** o diretótio `pp5-20262/`. 

---

### Passo 1: Gerar o arquivo compactado da sua solução

Execute o comando abaixo **no diretório pai** do projeto (o diretório que contém `pp5-20262/`):

```bash
tar zcvf nome-sobrenome-matricula.tar.gz pp5-20262/
```
---

### Passo 2: Submeter sua solução

Execute o comando abaixo **no mesmo diretório do Passo 1**:

```bash
bash pp5-20262/submit-answer.sh pp5 nome-sobrenome-matricula.tar.gz
```

Importante: a senha é `leda`

## Importante

* A correção da prova não é automática. Os testes que são executados quando você faz push são apenas testes de sanidade.

* Vou considerar sempre a última submissão antes do deadline final. 

* A nota será dada pelos testes no servidor e depois da correção que eu efetuar. Sempre tento corrigir o mais rápido possível. Portanto, tenha paciência.

* A nota será calculada a partir dos testes e análise manual do código. Essa análise manual vai considerar se a solução é eficiente, se não tem loops desnecessários etc.

* Só serão corrigidas as provas dos alunos que assinaram a lista de presença física no laboratório.
