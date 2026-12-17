# Algoritmos de Ordenação

Algoritmos de ordenação são métodos utilizados para organizar um conjunto de elementos seguindo uma determinada ordem, geralmente crescente ou decrescente.

A ordenação é uma operação fundamental na computação, pois facilita pesquisas, comparações e o processamento de dados.

## 📁 Organização

Os algoritmos estudados estão separados de acordo com sua complexidade de tempo:

| Categoria | Complexidade | Descrição |
|---|---|---|
| [Quadráticos](./01-quadraticos/) | O(n²) | Algoritmos que geralmente utilizam laços aninhados. |
| [Lineares](./02-lineares/) | O(n + k) | Algoritmos que podem ordenar sem depender exclusivamente de comparações entre elementos. |
| [O(n log n)](./03-logaritmicos/) | O(n log n) | Algoritmos eficientes para grandes conjuntos de dados. |
| [Parciais](./04-Parciais/) | Variável | Outros métodos e técnicas de ordenação estudados. |

## 📊 Comparação dos algoritmos

| Algoritmo | Melhor caso | Caso médio | Pior caso |
|---|---|---|---|
| Bubble Sort | O(n)* | O(n²) | O(n²) |
| Selection Sort | O(n²) | O(n²) | O(n²) |
| Insertion Sort | O(n) | O(n²) | O(n²) |
| Counting Sort | O(n + k) | O(n + k) | O(n + k) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) |
| Quick Sort | O(n log n) | O(n log n) | O(n²) |

*Bubble Sort pode apresentar melhor caso O(n) quando possui uma verificação de trocas e o vetor já está ordenado.*

## 📚 Conceitos importantes

- **Estabilidade:** preserva a ordem relativa de elementos com valores iguais.
- **Ordenação in-place:** realiza a ordenação utilizando pouca memória auxiliar.
- **Ordenação por comparação:** determina a ordem comparando elementos entre si.
- **Ordenação não baseada em comparação:** utiliza características dos valores, como ocorre no Counting Sort.
- **Ordenação parcial:** organiza apenas uma parte dos elementos ou seleciona os elementos de interesse.

## 💻 Implementações

Cada algoritmo possui implementações em duas linguagens:

- **C:** utilizando funções, vetores e manipulação de memória.
- **Java:** utilizando métodos, arrays e recursos da linguagem.

As implementações estão acompanhadas de explicações sobre o funcionamento e a análise de complexidade.

## 🎯 Objetivo

Reunir os principais algoritmos de ordenação estudados em AEDs II, documentando seu funcionamento, implementação e análise de desempenho.