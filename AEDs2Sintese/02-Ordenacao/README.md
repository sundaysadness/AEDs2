# Algoritmos de Ordenação

Algoritmos de ordenação são utilizados para organizar um conjunto de elementos seguindo uma determinada ordem, geralmente crescente ou decrescente.

Os algoritmos estudados estão organizados de acordo com suas características e complexidades.

---

## 01. Algoritmos Quadráticos — O(n²)

São algoritmos que, em geral, utilizam comparações e movimentações repetidas entre os elementos do vetor.

### 1.1. Ordenação por Seleção (Selection Sort)

Procura o menor elemento da parte não ordenada do vetor e o coloca na posição correta.

**Funcionamento:**

1. Procura o menor elemento do vetor.
2. Troca a posição do menor elemento com o primeiro elemento da parte não ordenada.
3. Considera a próxima posição como início da parte não ordenada.
4. Repete o processo até que todo o vetor esteja ordenado.

### 1.2. Ordenação por Inserção (Insertion Sort)

Divide o vetor em duas partes: uma ordenada, à esquerda, e outra ainda não ordenada, à direita.

**Funcionamento:**

1. Inicialmente, considera-se que a parte ordenada contém apenas o primeiro elemento do vetor.
2. Seleciona o primeiro elemento da parte não ordenada.
3. Percorre a parte ordenada de trás para frente, deslocando os elementos maiores uma posição à frente.
4. Insere o elemento selecionado na posição correta.
5. Repete o processo até que todo o vetor esteja ordenado.

### 1.3. Ordenação por Bolha (Bubble Sort)

Compara elementos adjacentes e realiza trocas quando estão fora de ordem.

**Funcionamento:**

1. Começa pela última posição da parte não ordenada do vetor.
2. Compara o elemento da posição atual com o elemento da posição anterior.
3. Se o elemento atual for menor, realiza a troca.
4. Desloca uma posição para a esquerda e repete as comparações até alcançar a primeira posição.
5. Ao final da passagem, o menor elemento da parte não ordenada estará em sua posição correta.
6. Repete o processo considerando a próxima parte não ordenada, até ordenar todo o vetor.

---

## 02. Algoritmos Lineares

São algoritmos cuja complexidade pode ser linear em relação à quantidade de elementos, dependendo das características dos dados de entrada.

### 2.1. Counting Sort

*Adicionar explicação do funcionamento, implementação e características.*

---

## 03. Algoritmos O(n log n)

São algoritmos que utilizam estratégias mais eficientes para ordenar grandes conjuntos de dados, geralmente baseadas na técnica de divisão e conquista.

### 3.1. QuickSort

Algoritmo de ordenação baseado na técnica de divisão e conquista.

**Funcionamento:**

1. Escolhe um elemento do vetor como pivô. Por exemplo:

   `pivo = vet[(esq + dir) / 2]`

2. Percorre o vetor a partir da esquerda enquanto `vet[i] < pivo`.
3. Percorre o vetor a partir da direita enquanto `vet[j] > pivo`.
4. Se `i <= j`, troca `vet[i]` com `vet[j]`.
5. Avança os índices e repete o processo enquanto `i <= j`.
6. Após a partição, realiza chamadas recursivas para ordenar as duas partes resultantes.

**Resultado da partição:**

- Parte esquerda: elementos menores ou iguais ao pivô.
- Parte direita: elementos maiores ou iguais ao pivô.

O processo é repetido recursivamente até que as partes tenham tamanho igual ou inferior a um.

### 3.2. MergeSort

Algoritmo de ordenação baseado na técnica de divisão e conquista, também conhecido como ordenação por intercalação.

**Funcionamento:**

1. Divide recursivamente o vetor em dois subvetores.
2. Continua dividindo até obter subvetores de tamanho igual a um.
3. Intercala os subvetores dois a dois, colocando os elementos na ordem correta.
4. Repete as intercalações até formar um único vetor completamente ordenado.

**Características:**

- Geralmente implementado de forma recursiva.
- Possui complexidade O(n log n) nos melhores, médios e piores casos.
- Utiliza memória auxiliar durante a intercalação.
- Não é considerado in-place na implementação convencional.

**Ordenação in-place:** um algoritmo é considerado in-place quando utiliza memória adicional constante, independentemente do tamanho da entrada.

---

## 04. Ordenação Parcial

Na ordenação parcial, dado um vetor com `n` elementos, desejamos que apenas os `k` primeiros elementos (menores) fiquem ordenados.

**Características:**

- Quando `k = 1`, o problema se reduz a encontrar o menor elemento do conjunto.
- Quando `k = n`, temos o problema clássico de ordenação completa.
- Normalmente, considera-se que `n >> k`, ou seja, a quantidade total de elementos é muito maior que a quantidade de elementos que desejamos ordenar.

**Objetivo:** evitar ordenar todos os elementos quando precisamos apenas dos primeiros `k` menores elementos.

---

## 05. Comparação de Complexidades

| Algoritmo | Melhor caso | Caso médio | Pior caso |
|---|---:|---:|---:|
| Selection Sort | O(n²) | O(n²) | O(n²) |
| Insertion Sort | O(n) | O(n²) | O(n²) |
| Bubble Sort* | O(n) | O(n²) | O(n²) |
| Counting Sort | O(n + k) | O(n + k) | O(n + k) |
| QuickSort | O(n log n) | O(n log n) | O(n²) |
| MergeSort | O(n log n) | O(n log n) | O(n log n) |

*Bubble Sort considera uma implementação otimizada com verificação de trocas.*

---

## 06. Implementações

As implementações dos algoritmos estão organizadas em subpastas, com códigos em C e Java.

Cada implementação possui uma demonstração de execução, permitindo visualizar o vetor antes e depois da ordenação.