# Arrays e Matrizes em Java

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)

Lista com 50 exercícios resolvidos de arrays em Java: 30 com arrays unidimensionais (vetores) e 20 com arrays bidimensionais (matrizes). Todos os programas leem os dados do teclado com `Scanner` e percorrem as estruturas com `for`.

## Conceitos praticados

- Declaração e preenchimento de arrays (`int[]`, `double[]`, `String[]`) e matrizes (`int[][]`, `double[][]`)
- Percorrer estruturas com `for` usando `.length`
- Acumuladores, contadores e cálculo de média
- Busca de maior e menor valor
- Busca de elementos com variável `boolean`
- Métodos de `String`: `.equals()`, `.equalsIgnoreCase()`, `.length()` e `charAt()`
- Arrays paralelos (o mesmo índice relaciona nome e nota, produto e quantidade)
- Troca de valores com variável auxiliar
- `for` aninhado para comparar elementos e percorrer matrizes
- Soma por linha e por coluna, diagonais e matriz transposta
- Menu com `switch` e `do while`
- Saída formatada com `printf`

## Estrutura do projeto

```
exercicios-arrays-java/
├── Array01.java ... Array30.java     # Parte 1: arrays (vetores)
├── Matriz31.java ... Matriz50.java   # Parte 2: arrays bidimensionais (matrizes)
└── README.md
```

Cada arquivo tem seu próprio método `main` e pode ser executado separadamente.

## Parte 1: Arrays

| Nº | Exercício | O que o programa faz | Conceito-chave |
|----|-----------|----------------------|----------------|
| 01 | Guardando nomes | Lê 5 nomes e lista todos | `String[]` + `nextLine()` |
| 02 | Guardando idades | Lê 6 idades e exibe cada uma | `int[]` + `nextInt()` |
| 03 | Soma de números | Soma 5 números | Acumulador |
| 04 | Média de notas | Calcula a média de 4 notas | `soma / notas.length` |
| 05 | Maior número | Encontra o maior entre 6 números | `maior = numeros[0]` |
| 06 | Menor número | Encontra o menor entre 6 números | `menor = numeros[0]` |
| 07 | Contar pares | Conta os pares entre 10 números | `% 2 == 0` |
| 08 | Contar ímpares | Conta os ímpares entre 10 números | `% 2 != 0` |
| 09 | Positivos, negativos e zeros | Classifica 10 números | `if / else if / else` |
| 10 | Notas acima da média | Mostra as notas maiores que a média | Dois laços: somar e comparar |
| 11 | Buscar nome | Informa se um nome está cadastrado | `.equals()` |
| 12 | Buscar número e posição | Mostra em qual posição o número está | `boolean encontrado` |
| 13 | Contar repetição | Conta quantas vezes um número aparece | Contador |
| 14 | Valores ao contrário | Exibe o array na ordem inversa | `for` de `length - 1` até `0` |
| 15 | Dobro dos valores | Mostra o dobro de cada número | `numeros[i] * 2` |
| 16 | Segundo array com dobro | Cria um novo array com os valores dobrados | `dobros[i] = numeros[i] * 2` |
| 17 | Aprovados e reprovados | Conta aprovados (nota ≥ 7) e reprovados | Contadores com `if / else` |
| 18 | Maior, menor nota e média | Calcula os três em um único laço | `double[]` |
| 19 | Trocar primeiro e último | Troca as pontas do array | Variável `temporario` |
| 20 | Verificar número repetido | Informa se existe número repetido | `for` aninhado com `j = i + 1` |
| 21 | Somar dois arrays | Gera um terceiro array com as somas | `soma[i] = array1[i] + array2[i]` |
| 22 | Comparar dois arrays | Verifica se os arrays são iguais | `boolean iguais = true` |
| 23 | Multiplicar todos os valores | Multiplica cada valor por um número informado | `numeros[i] * multiplicador` |
| 24 | Somar apenas os pares | Soma só os números pares | `if` antes de acumular |
| 25 | Somar apenas os ímpares | Soma só os números ímpares | `% 2 != 0` (funciona com negativos) |
| 26 | Nomes com mais de 5 letras | Filtra nomes pelo tamanho | `.length()` |
| 27 | Nomes que começam com A | Conta nomes iniciados por "A" ou "a" | `charAt(0)` |
| 28 | Relatório de alunos | Mostra nome, nota e situação de cada aluno | Arrays paralelos + `printf` |
| 29 | Menu de busca | Lista, busca e conta produtos; opção 4 para sair | `switch` + `do while` |
| 30 | Sistema simples de estoque | Mostra os produtos com menos de 5 unidades | Arrays paralelos |

## Parte 2: Matrizes

| Nº | Exercício | O que o programa faz | Conceito-chave |
|----|-----------|----------------------|----------------|
| 31 | Criar matriz 2×3 | Lê e exibe a matriz em formato de tabela | `int[][]` + `for` aninhado |
| 32 | Soma da matriz | Soma todos os valores de uma 3×3 | Acumulador em `for` aninhado |
| 33 | Maior valor da matriz | Encontra o maior valor | `maior = matriz[0][0]` |
| 34 | Menor valor da matriz | Encontra o menor valor | `menor = matriz[0][0]` |
| 35 | Soma de cada linha | Soma cada linha de uma 3×4 | `somaLinha` zerada a cada linha |
| 36 | Soma de cada coluna | Soma cada coluna de uma 3×4 | O `for` de fora controla a coluna |
| 37 | Média de cada aluno | Calcula a média de cada linha (4 alunos × 3 notas) | `soma / notas[i].length` |
| 38 | Boletim com nomes | Mostra nome, notas, média e situação | Array de nomes + matriz de notas |
| 39 | Diagonal principal | Exibe `[0][0]`, `[1][1]` e `[2][2]` | `matriz[i][i]` |
| 40 | Soma da diagonal principal | Soma apenas a diagonal principal | `if (i == j)` |
| 41 | Diagonal secundária | Exibe `[0][2]`, `[1][1]` e `[2][0]` | Coluna = `length - 1 - i` |
| 42 | Contar pares na matriz | Conta os pares de uma 4×4 | `% 2 == 0` |
| 43 | Positivos, negativos e zeros | Classifica os valores de uma 3×3 | `if / else if / else` |
| 44 | Buscar valor na matriz | Mostra a linha e a coluna do valor | `boolean encontrado` |
| 45 | Trocar linha 0 com linha 2 | Troca as linhas, coluna por coluna | Variável `temporario` |
| 46 | Trocar coluna 0 com coluna 2 | Troca as colunas, linha por linha | Variável `temporario` |
| 47 | Multiplicar matriz por um número | Multiplica todos os valores pelo número informado | `matriz[i][j] * multiplicador` |
| 48 | Matriz transposta | Transforma uma 2×3 em uma 3×2 | `transposta[j][i] = matriz[i][j]` |
| 49 | Vendas por vendedor | Mostra o total de cada vendedor e quem vendeu mais | Soma por linha + maior total |
| 50 | Estoque por loja | Mostra totais por loja e por produto e a loja com mais itens | Soma por linha e por coluna |

## Aprendizados

- `.length` (sem parênteses) é o tamanho do array; `.length()` (com parênteses) é o tamanho de uma `String`.
- Os índices começam em 0, por isso as mensagens usam `i + 1` para numerar os itens para o usuário.
- `String` se compara com `.equals()`, nunca com `==`.
- Depois de `nextInt()` ou `nextDouble()`, um `nextLine()` extra limpa o Enter que sobra antes de ler um texto.
- Maior e menor começam com o primeiro elemento, e não com 0, para funcionar também com números negativos.
- Em matrizes, `matriz.length` é o número de linhas e `matriz[0].length` é o número de colunas.
- Arrays numéricos já começam preenchidos com 0, o que permite acumular direto em `totais[i] += ...`.

## Como executar

**Pré-requisito:** JDK 8 ou superior (testado com o JDK 21).

### Pela IDE (IntelliJ, NetBeans, Eclipse ou VS Code)

1. Abra a pasta do projeto na IDE ou copie os arquivos `.java` para a pasta `src` de um projeto Java.
2. Abra o exercício desejado e execute o método `main` (botão Run).

### Pelo terminal

```bash
cd exercicios-arrays-java
javac -encoding UTF-8 *.java
java Array01
```

Troque `Array01` pelo nome da classe que quiser executar.

### Números com casas decimais

O `Scanner` segue o idioma do sistema. Em um Windows em português, digite notas e valores com **vírgula** (`7,5`). Com ponto (`7.5`), o programa gera `InputMismatchException`.

## Exemplos de saída

```
$ java Array28
Nome do aluno 1: Ana
Nota de Ana: 8
Nome do aluno 2: Bruno
Nota de Bruno: 5,5
(...)

----- RELATÓRIO -----
Ana - Nota: 8,00 - Aprovado
Bruno - Nota: 5,50 - Reprovado
Carla - Nota: 7,00 - Aprovado
Diego - Nota: 6,90 - Reprovado
Eduarda - Nota: 10,00 - Aprovado
```

```
$ java Matriz48
Digite o valor da posição [0][0]: 1
Digite o valor da posição [0][1]: 2
(...)
Digite o valor da posição [1][2]: 6

Matriz original (2x3):
1       2       3
4       5       6

Matriz transposta (3x2):
1       4
2       5
3       6
```

## Autor

Desenvolvido por **Gustavo Steferson de Souza Rocha**, estudante de Análise e Desenvolvimento de Sistemas.
