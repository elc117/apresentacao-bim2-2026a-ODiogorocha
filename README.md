# Trabalho de Herança em Java

## Disciplina

Programação Orientada a Objetos

---

# Integrantes

* Diogo Rocha Marques

---

# Objetivo do Trabalho

O objetivo deste trabalho foi aplicar os principais conceitos de Programação Orientada a Objetos (POO) em Java, especialmente:

* Herança
* Polimorfismo
* Sobrescrita de métodos (`@Override`)
* Encapsulamento
* Uso de listas com objetos heterogêneos
* Organização em classes

O trabalho foi dividido em duas partes:

1. Sistema de gerenciamento de assignments
2. Sistema de quiz com herança

---

# Parte 1 — Herança em Assignments

## Descrição

Foi desenvolvido um sistema para gerenciamento de tarefas (`Assignment`) utilizando herança.

A classe base representa uma tarefa comum e a classe derivada representa tarefas em grupo.

---

# Estrutura das Classes

## Classe `Assignment`

Classe base responsável por representar uma tarefa genérica.

### Atributos

| Atributo    | Tipo      | Descrição               |
| ----------- | --------- | ----------------------- |
| dueDate     | LocalDate | Data de entrega         |
| description | String    | Descrição da tarefa     |
| pending     | boolean   | Indica se está pendente |
| submitDate  | LocalDate | Data de envio           |

### Métodos principais

| Método      | Função                        |
| ----------- | ----------------------------- |
| complete()  | Marca a tarefa como concluída |
| daysLeft()  | Calcula dias restantes        |
| getStatus() | Retorna status da tarefa      |
| message()   | Retorna mensagem da tarefa    |

---

## Classe `GroupAssignment`

Classe derivada de `Assignment`.

Representa tarefas em grupo.

### Atributo adicional

| Atributo  | Tipo   | Descrição            |
| --------- | ------ | -------------------- |
| teamMates | String | Nome dos integrantes |

### Sobrescrita

Foi utilizado `@Override` para modificar o método `message()`.

---

# Conceitos Utilizados na Parte 1

## Herança

```java
public class GroupAssignment extends Assignment
```

A classe filha herda atributos e métodos da classe pai.

---

## Polimorfismo

```java
ArrayList<Assignment>
```

A lista consegue armazenar:

* `Assignment`
* `GroupAssignment`

---

## Sobrescrita de métodos

```java
@Override
public String message()
```

A classe filha modifica o comportamento herdado.

---

# Evidência de Execução — Parte 1

## Exemplo de saída

```text
==> Printing all assignment **OBJECTS**:
dueDate=2024-11-28,description=game,pending=true,submitDate=null
dueDate=2024-11-01,description=java01,pending=true,submitDate=null

==> Printing all assignment **MESSAGES**:
Group Assignment game is due in 18 days - call teamMate1, teamMate2
Assignment java01 is Late
Group Assignment java02 is Late - call teamMate1
```

---

## GIF / Vídeo da execução

Adicionar aqui:

* GIF demonstrando compilação
* GIF demonstrando execução
* Vídeo curto mostrando o funcionamento

Exemplo:

```text
/docs/videos/parte1.gif
```

---

# Parte 2 — Sistema de Quiz com Herança

## Descrição

Foi desenvolvido um sistema de quiz orientado a objetos utilizando herança.

O sistema possui:

* Classe base `Question`
* Classes derivadas para diferentes tipos de perguntas
* Classe `Quiz` para gerenciamento
* Classe `Main` para execução

---

# Estrutura das Classes

## Classe `Question`

Classe base do sistema.

### Atributos

| Atributo  | Tipo   | Descrição             |
| --------- | ------ | --------------------- |
| statement | String | Enunciado da pergunta |
| answer    | String | Resposta correta      |

### Métodos principais

| Método         | Função                   |
| -------------- | ------------------------ |
| checkAnswer()  | Verifica resposta        |
| showQuestion() | Mostra pergunta          |
| toString()     | Converte objeto em texto |

---

## Classe `TrueFalseQuestion`

Classe derivada para perguntas verdadeiro/falso.

### Exemplo

```text
Java é uma linguagem orientada a objetos?
(true/false)
```

---

## Classe `MultipleChoiceQuestion`

Classe derivada para perguntas de múltipla escolha.

### Atributos adicionais

| Atributo |
| -------- |
| optionA  |
| optionB  |
| optionC  |
| optionD  |

---

## Classe `Quiz`

Responsável por armazenar e gerenciar perguntas.

### Métodos principais

| Método             | Função                  |
| ------------------ | ----------------------- |
| addQuestion()      | Adiciona pergunta       |
| showAllQuestions() | Mostra perguntas        |
| randomQuestion()   | Sorteia pergunta        |
| getQuestion()      | Retorna pergunta        |
| getQuestionCount() | Quantidade de perguntas |

---

# Conceitos Utilizados na Parte 2

## Herança

```java
extends Question
```

As classes especializadas herdam da classe base.

---

## Polimorfismo

```java
ArrayList<Question>
```

A lista consegue armazenar diferentes tipos de perguntas.

---

## Encapsulamento

Uso de métodos para acessar informações das classes.

---

## Sobrescrita de métodos

```java
@Override
public void showQuestion()
```

Cada tipo de pergunta possui comportamento específico.

---

# Evidência de Execução — Parte 2

## Exemplo de execução

```text
=== QUIZ ===

Java é uma linguagem orientada a objetos? (true/false)
Sua resposta: true
Resposta correta!

Python é um banco de dados? (true/false)
Sua resposta: true
Resposta incorreta!

Qual linguagem é usada no desenvolvimento Android?
A) Java
B) HTML
C) CSS
D) Photoshop

Sua resposta: A
Resposta correta!
```

---

## GIF / Vídeo da execução

![parte 1](/docs/Img/parte1.gif)

![parte 2](/docs/Img/parte2.gif)

![parte 3](/docs/Img/parte3.gif)

---

# Como Compilar

## Compilar todos os arquivos

```bash
javac *.java
```

---

# Como Executar

```bash
java Main
```

---

# Estrutura do Projeto

```text
.
├── Main.java
├── Quiz.java
├── Question.java
├── TrueFalseQuestion.java
├── MultipleChoiceQuestion.java
└── README.md
```

---


# Comentários Pessoais Sobre as Referências

A documentação oficial da Oracle foi utilizada principalmente para compreender:

* funcionamento de herança
* sobrescrita de métodos
* uso correto do `@Override`
* funcionamento do `ArrayList`
* manipulação de datas com `LocalDate`

A documentação foi importante porque apresenta exemplos oficiais e explica o comportamento interno das classes utilizadas.

Também foi importante para entender boas práticas de orientação a objetos em Java.

---

# Dificuldades Encontradas

Durante o desenvolvimento ocorreram alguns problemas relacionados a:

* comparação de `String` usando `==`
* uso incorreto de `LocalDate`
* diferenças entre `private`, `protected` e `public`
* implementação correta de herança
* entendimento do uso de `super()`
* sobrescrita de métodos

Esses problemas foram corrigidos ao longo do desenvolvimento.

---

# Fontes de Referência

## Documentação Oficial Java

### Oracle Java Documentation

[https://docs.oracle.com/javase/tutorial/java/IandI/](https://docs.oracle.com/javase/tutorial/java/IandI/)

### Classe ArrayList

[https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html](https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html)

### Classe LocalDate

[https://docs.oracle.com/javase/8/docs/api/java/time/LocalDate.html](https://docs.oracle.com/javase/8/docs/api/java/time/LocalDate.html)

---