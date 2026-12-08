# Sistema de Atendimento de Clínica

## Projeto de Estrutura de Dados I

**Aluno:** Gabriel Duarte Santos

---

## 1. Descrição do Projeto

O projeto consiste em um sistema de atendimento de uma clínica, desenvolvido utilizando as linguagens Java e C.

O sistema permite cadastrar pacientes, listar, buscar, ordenar e remover pacientes, além de organizar a fila de atendimento e registrar operações realizadas.

O objetivo é demonstrar, na prática, os conceitos de estruturas de dados, programação modular, recursividade, ponteiros e gerenciamento dinâmico de memória estudados na disciplina de Estrutura de Dados I.

---

## 2. Funcionalidades em Java

- Cadastrar pacientes.
- Listar pacientes cadastrados.
- Buscar pacientes pelo nome.
- Ordenar pacientes em ordem alfabética.
- Remover pacientes.
- Colocar pacientes na fila de atendimento.
- Atender o próximo paciente.
- Visualizar a fila de atendimento.
- Listar pacientes utilizando recursividade.
- Consultar o histórico de operações.
- Remover o último registro do histórico.
- Salvar e carregar pacientes em arquivo de texto.

---

## 3. Estruturas de Dados em Java

### Array

Foi utilizado um array de objetos `Paciente` para armazenar os pacientes cadastrados.

O array permite armazenar, percorrer, buscar e ordenar os pacientes.

### Enum

Foi criado o enum `Prioridade`, que representa os níveis de prioridade dos pacientes:

- `NORMAL`
- `URGENTE`

### Pilha

Foi implementada uma pilha própria utilizando a classe `Pilha<T>`.

Operações:
- Empilhar.
- Desempilhar.
- Consultar o topo.

A pilha é utilizada para registrar o histórico das operações realizadas.

**Observação:** a opção de desfazer remove o último registro da pilha, mas não reverte as alterações realizadas no cadastro.

### Lista Encadeada

Foi implementada uma lista própria utilizando nós encadeados.

Operações:
- Inserir elementos.
- Buscar elementos.
- Remover elementos.
- Listar elementos.

A lista é utilizada para organizar os pacientes cadastrados.

### Fila FIFO

Foi implementada uma fila própria utilizando nós encadeados.

Operações:
- Enfileirar pacientes.
- Desenfileirar pacientes.
- Consultar o primeiro elemento.
- Listar a fila.

A fila segue o princípio FIFO (First In, First Out), no qual o primeiro paciente a entrar é o primeiro a ser atendido.

### Recursividade

Foi implementado um método recursivo para percorrer e listar os pacientes cadastrados.

O método utiliza uma condição de parada para finalizar a execução quando todos os pacientes forem percorridos.

### Persistência de Dados

Os pacientes cadastrados são armazenados no arquivo `pacientes.txt`.

Ao iniciar o programa, os dados são carregados automaticamente, evitando que os cadastros sejam perdidos ao encerrar a aplicação.

---

## 4. Implementações em C

Além do sistema em Java, foram desenvolvidos programas em C para demonstrar conceitos de manipulação de memória e estruturas de dados.

### Ponteiros

O arquivo `ponteiros.c` demonstra a utilização de ponteiros para acessar e modificar os dados de um paciente diretamente na memória.

### Alocação Dinâmica de Memória

O arquivo `lista_dinamica.c` demonstra:

- `malloc`: reserva espaço na memória.
- `realloc`: redimensiona o espaço reservado.
- `free`: libera a memória utilizada.

Foi utilizada uma estrutura de pacientes para demonstrar o gerenciamento dinâmico de memória.

### Union

O arquivo `union.c` demonstra a utilização de `union` para compartilhar a mesma região de memória entre diferentes informações complementares do paciente.

Foram utilizados dois campos:

- Número do convênio.
- Observação médica.

Uma variável de controle identifica qual informação está sendo utilizada.

---

## 5. Organização do Projeto

```text
PROJETO-ESTRUTURA-DE-DADOS/
│
├── java/
│   ├── README.md
│   └── src/
│       ├── Main.java
│       ├── modelos/
│       │   ├── Paciente.java
│       │   └── Prioridade.java
│       └── estruturas/
│           ├── Pilha.java
│           ├── Lista.java
│           └── Fila.java
│
├── c/
│   ├── ponteiros.c
│   ├── lista_dinamica.c
│   └── union.c
│
└── app-desktop/
    └── App.java
```

---

## 6. Como Executar o Projeto Java

É necessário ter o Java JDK instalado.

No terminal, entre na pasta `java/src`:

```powershell
cd java/src
```

Compile os arquivos:

```powershell
javac Main.java modelos\Paciente.java modelos\Prioridade.java estruturas\Pilha.java estruturas\Lista.java estruturas\Fila.java
```

Execute:

```powershell
java Main
```

---

## 7. Como Executar os Programas em C

É necessário ter um compilador GCC instalado, como o disponibilizado pelo MSYS2.

Na raiz do projeto, compile e execute cada programa separadamente.

### Ponteiros

```powershell
gcc c\ponteiros.c -o c\ponteiros.exe
.\c\ponteiros.exe
```

### Alocação Dinâmica

```powershell
gcc c\lista_dinamica.c -o c\lista_dinamica.exe
.\c\lista_dinamica.exe
```

### Union

```powershell
gcc c\union.c -o c\union.exe
.\c\union.exe
```

---

## 8. Tecnologias Utilizadas

- Java.
- Linguagem C.
- Java JDK.
- GCC.
- MSYS2.
- Visual Studio Code.
- Git e GitHub.

---

## 9. Considerações Finais

O desenvolvimento deste projeto permitiu aplicar os conceitos estudados na disciplina de Estrutura de Dados I, utilizando diferentes estruturas de dados e técnicas de programação.

Foram implementadas estruturas próprias em Java, como pilha, lista encadeada e fila, além de conceitos de recursividade e persistência de dados.

Em C, foram trabalhados ponteiros, alocação dinâmica de memória e união de dados utilizando `union`.

O projeto demonstra a aplicação prática dos conteúdos estudados durante a disciplina.