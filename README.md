# Padrão Flyweight: Campo de Batalha

Este projeto é uma demonstração prática do Padrão de Projeto Estrutural **Flyweight**. O objetivo é gerenciar a criação de um grande número de unidades (Soldados) em um jogo, minimizando o uso de memória ao compartilhar o estado comum entre elas.

## Objetivo

Criar múltiplos objetos `Soldado` com diferentes estados individuais (posição), mas garantindo que o estado comum (`Rank` ou Patente) seja **reutilizado** e **compartilhado** através de uma fábrica.

## Padrão Flyweight

O padrão Flyweight atua para otimizar o uso de memória, separando o estado do objeto em duas categorias:

1.  **Estado Intrínseco (Compartilhável)**: Dados que são constantes e podem ser compartilhados entre vários objetos. No nosso caso, é o **Rank** (nome, bônus de ataque/defesa).
2.  **Estado Extrínseco (Não Compartilhável)**: Dados que são únicos para cada objeto e devem ser mantidos pelo cliente. No nosso caso, é a **Posição** (`posicaoX`, `posicaoY`) e o `id` do **Soldado**.

## Estrutura do Projeto

O projeto é composto por quatro classes principais que definem o padrão:

| Classe | Papel no Flyweight | Descrição |
| :--- | :--- | :--- |
| `Rank.java` | **Flyweight Concreto** | Contém o estado intrínseco. Uma única instância é criada para cada tipo de patente (ex: Recruta, Sargento). |
| `RankFactory.java` | **Flyweight Factory** | Gerencia um mapa (`HashMap`) de instâncias de `Rank`. Garante que um objeto `Rank` seja criado apenas uma vez e reutilizado nas chamadas subsequentes. |
| `Soldado.java` | **Contexto/Cliente** | Contém o estado extrínseco (posição) e mantém uma referência ao objeto `Rank` compartilhado. |
| `CampoDeBatalha.java` | **Cliente Agregador** | Classe principal que simula o campo de batalha, orquestrando a criação dos soldados usando a `RankFactory`. |

## Demonstração da Eficiência

Em uma aplicação de jogo com, por exemplo, 1000 soldados, mas apenas 3 patentes (Recruta, Cabo, Sargento):

* **Sem Flyweight**: Seriam criados 1000 objetos `Rank` (um para cada `Soldado`).
* **Com Flyweight**: Serão criados apenas **3** objetos `Rank` (os Flyweights), que serão referenciados pelos 1000 objetos `Soldado`.


Essa diferença resulta em uma economia significativa de memória.

## Diagrama de Classes
![Diagrama de Classes](PadraoFlyweight.png)

