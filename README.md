# VolleyStats

Trabalho de Estruturas de Dados e Algoritmos de Ordenação.

O VolleyStats é um programa em Java para registrar e acompanhar sets de vôlei. O usuário pode marcar pontos, corrigir o placar, consultar o histórico e organizar os registros por diferentes critérios.

## Funcionalidades

- Criar sets de 25 ou 15 pontos, com diferença mínima de dois pontos para vencer.
- Registrar pontos por ataque, bloqueio, ace ou erro do adversário.
- Desfazer e refazer pontos.
- Listar os pontos do mais recente ao mais antigo.
- Ordenar por data e horário, tipo de ponto ou nome da equipe.
- Consultar placar, sets ganhos, histórico e estatísticas.

## Estrutura de dados

Escolhemos a pilha porque, durante um set, pode ser necessário corrigir o último ponto registrado. A pilha segue o princípio LIFO (último a entrar, primeiro a sair).

A classe `PilhaPontos` utiliza um vetor de objetos `Ponto` e uma variável que indica o topo. Quando o vetor fica cheio, sua capacidade é duplicada. Não foi utilizada uma pilha pronta do Java.

Uma segunda pilha guarda os pontos desfeitos, permitindo restaurá-los. Quando um novo ponto é registrado, essa segunda pilha é esvaziada.

## Algoritmo de ordenação

Utilizamos o Bubble Sort para ordenar os pontos por data, tipo ou equipe. Ele compara dois pontos vizinhos e troca suas posições se estiverem fora de ordem. Escolhemos esse algoritmo por ser simples e porque um set geralmente tem poucos pontos.

Criamos uma cópia dos pontos antes de ordenar para não modificar a pilha original e evitar problemas na função de desfazer. O algoritmo possui complexidade O(n²) no pior caso e O(n) no melhor caso, quando não há trocas.

## Adaptação da proposta

| Campo da atividade | Campo no programa |
| --- | --- |
| ID ou código | Código do ponto (ex.: S1-P1) |
| Nome | Nome da equipe |
| Data de entrega | Data e horário do ponto |
| Prioridade | Tipo de ponto (1 a 4) |
| Inserir tarefa | Registrar ponto |
| Remover tarefa | Desfazer último ponto |
| Listar tarefas | Listar pontos |
| Ordenar tarefas | Ordenar pontos com Bubble Sort |

A prioridade é uma convenção do programa para a ordenação: ace (1), bloqueio (2), ataque (3) e erro adversário (4). Todos valem um ponto no placar.

## Arquivos

| Arquivo | Função |
| --- | --- |
| Main.java | Menu e entrada de dados |
| Ponto.java | Dados de cada ponto |
| PilhaPontos.java | Implementação da pilha |
| SetVolei.java | Controle do placar e regras do set |
| BubbleSort.java | Ordenação dos pontos |
| HistoricoSets.java | Armazenamento e consulta dos sets |

## Como executar

É necessário ter o JDK 17 ou superior (versão usada como referência para compilar) instalado. No terminal, dentro da pasta do projeto:

```bash
javac *.java
java Main
```

Também é possível abrir a pasta no VS Code e executar a classe `Main`.

## Exemplo de uso

1. Crie um set com duas equipes diferentes.
2. Registre pontos para as equipes.
3. Liste os pontos ou escolha um critério de ordenação.
4. Desfaça e refaça um ponto para conferir a alteração do placar.
5. Consulte as estatísticas e o histórico.

Uma execução de exemplo está em [exemplos/execucao.txt](exemplos/execucao.txt).

Os dados ficam na memória enquanto o programa está aberto. O sistema controla sets independentes, não uma tabela completa de campeonato.

## Prints do programa

### Menu principal

![Menu principal](prints/menu.png)

### Registro de ponto e placar

![Registro de ponto](prints/placar.png)

### Estatísticas do set

![Estatísticas](prints/estatisticas.png)

## Relatório

[Relatório do trabalho em PDF](RELATORIO.pdf), com as justificativas e os prints da execução.

## Autor

Arthur de Morais Clavijo
