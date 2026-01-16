# 🎓 Sistema de Gestão Acadêmica

> *Uma solução robusta para gerenciar cursos, turmas, disciplinas, professores e alunos em uma instituição de ensino*

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![OOP](https://img.shields.io/badge/Paradigm-OOP-blue?style=for-the-badge)](https://en.wikipedia.org/wiki/Object-oriented_programming)
[![Inheritance](https://img.shields.io/badge/Concept-Inheritance-green?style=for-the-badge)](https://en.wikipedia.org/wiki/Inheritance_(object-oriented_programming))
[![Console](https://img.shields.io/badge/Interface-Console-orange?style=for-the-badge)](https://en.wikipedia.org/wiki/Command-line_interface)

## 🎯 Visão Geral

O **Sistema de Gestão Acadêmica** é uma aplicação Java console que demonstra os princípios avançados da **Programação Orientada a Objetos (POO)**, com foco especial em **Herança** e **Polimorfismo**. Este projeto simula um sistema real de instituição de ensino superior, onde cursos contêm turmas com disciplinas, professores e alunos organizados de forma hierárquica.

### ✨ Por que este projeto é especial?

- 🏗️ **Arquitetura Hierárquica**: Implementação clara de relações compostas entre objetos
- 🔄 **Sistema de Herança**: Conceitos avançados de especialização de classes
- 📊 **Gestão Complexa**: Armazenamento estruturado com ArrayList para coleções dinâmicas
- 🎮 **Interface Completa**: Menu interativo com 7 operações principais
- 🛡️ **Tratamento Robusto**: Gerenciamento adequado de entradas do usuário
- 🎓 **Abstração Multilíveis**: Múltiplos níveis de abstração e composição

## 🏛️ Arquitetura do Sistema

### Diagrama de Classes UML

```
┌─────────────────────┐
│      Curso          │
├─────────────────────┤
│ - endereco: String  │
│ + turmas[]: Turma[] │
├─────────────────────┤
│ + insereTurma()     │
│ + excluirTurma()    │
│ + imprimeCurso()    │
└─────────────────────┘
         ◇
         │ (composição 1:n)
         │
┌─────────────────────┐
│      Turma          │
├─────────────────────┤
│ + modalidades[]     │◇─────┐
│ + alunos[]          │      │
├─────────────────────┤      │
│ + insereModalidade()│      │
│ + insereAluno()     │      │
│ + excluirAluno()    │      │
│ + imprimeTurma()    │      │
└─────────────────────┘      │
         ◇                    │
         │ (composição 1:n)   │
         │                    │
         │    ┌───────────────┘
         │    │
         │    ├──────────────────────┐
         │    │                      │
┌──────────────────────┐    ┌─────────────────────┐
│   Modalidade         │    │      Aluno          │
├──────────────────────┤    ├─────────────────────┤
│ - descricao: String  │    │ - matricula: int    │
│ - professor: Prof.   │◇───│ - nome: String      │
│ - quantVagas: int    │    │ - cpf: String       │
│ - horarioInicio: int │    ├─────────────────────┤
│ - horarioFim: int    │    │ + retornaAluno()    │
├──────────────────────┤    └─────────────────────┘
│ + retornaModalidade()│
└──────────────────────┘
         ◇
         │ (composição 1:1)
         │
┌──────────────────────┐
│    Professor         │
├──────────────────────┤
│ - nome: String       │
│ - titulacaoMaxima    │
│ - graduacao: String  │
├──────────────────────┤
│ + retornaProfessor() │
└──────────────────────┘
```

### 🔧 Componentes Principais

#### 📚 **Classe Curso**
- **Responsabilidade**: Gerenciar dados do curso e suas turmas
- **Características**:
  - Armazena endereço do curso
  - Mantém ArrayList dinâmico de turmas
  - Operações CRUD para turmas
  - Exibição formatada dos dados

#### 👥 **Classe Turma**
- **Responsabilidade**: Agregar modalidades de disciplinas e alunos matriculados
- **Características**:
  - ArrayList dinâmico de modalidades
  - ArrayList dinâmico de alunos
  - Gerenciamento de vagas por disciplina
  - Integração entre professores, disciplinas e alunos

#### 📖 **Classe Modalidade**
- **Responsabilidade**: Representar uma disciplina com seus detalhes
- **Características**:
  - Descrição da disciplina
  - Referência ao professor responsável
  - Horários de início e fim
  - Quantidade de vagas disponíveis
  - Composição com Professor

#### 👨‍🎓 **Classe Aluno**
- **Responsabilidade**: Representar dados do aluno
- **Características**:
  - Matrícula única como identificador
  - Nome e CPF do aluno
  - Getters e setters para acesso controlado
  - Método de formatação de dados

#### 👨‍🏫 **Classe Professor**
- **Responsabilidade**: Representar dados do professor
- **Características**:
  - Nome do professor
  - Titulação máxima (especialista, mestre, doutor, pós-doutor)
  - Área de graduação
  - Múltiplos construtores para flexibilidade
  - Método de formatação de dados

#### 🖥️ **Classe App**
- **Responsabilidade**: Interface e controle do sistema
- **Características**:
  - Menu interativo com 7 operações principais
  - Gerenciamento dinâmico de cursos com ArrayList
  - Controle de fluxo completo do aplicativo
  - Tratamento robusto de entrada

## 🚀 Funcionalidades Implementadas

### 1️⃣ **Adicionar Curso**
```java
// Criação dinâmica de cursos com turmas
Curso curso = new Curso(endereco);
ArrayList<Curso> cursos = new ArrayList<>();
cursos.add(curso);
```
- ✅ Entrada do nome/endereço do curso
- ✅ Criação automática de turma padrão
- ✅ Adição de modalidade (disciplina) à turma
- ✅ Cadastro de professor responsável
- ✅ Definição de horários e vagas
- ✅ Adição de alunos matriculados

### 2️⃣ **Adicionar Turma ao Curso**
- ✅ Seleção de curso existente
- ✅ Criação de nova turma no curso
- ✅ Adição de modalidades na turma
- ✅ Validação de limites

### 3️⃣ **Excluir Turma do Curso**
- ✅ Listagem de cursos disponíveis
- ✅ Seleção de turma por índice
- ✅ Remoção segura da turma

### 4️⃣ **Adicionar Aluno na Turma**
- ✅ Seleção de curso e turma
- ✅ Entrada de dados do aluno (matrícula, nome, CPF)
- ✅ Verificação de vagas disponíveis
- ✅ Validação de limites

### 5️⃣ **Adicionar Modalidade na Turma**
- ✅ Seleção de turma
- ✅ Entrada de descricao da disciplina
- ✅ Definição de horários
- ✅ Cadastro de professor
- ✅ Definição de quantidade de vagas

### 6️⃣ **Imprimir Curso Completo**
- ✅ Seleção de curso por índice
- ✅ Exibição de todas as turmas
- ✅ Detalhes de modalidades e professores
- ✅ Lista completa de alunos

### 7️⃣ **Imprimir Turma Específica**
- ✅ Seleção de turma
- ✅ Formatação clara dos dados
- ✅ Listagem de disciplinas e professores
- ✅ Dados dos alunos matriculados

## 🎓 Conceitos de POO Demonstrados

### 🏗️ **Encapsulamento**
```java
public class Aluno {
    private int matricula;      // Privado
    private String nome;        // Privado
    private String cpf;         // Privado
    
    public String getNome() {   // Acesso controlado
        return nome;
    }
    
    public void setNome(String nome) { // Modificação controlada
        this.nome = nome;
    }
}
```

### 🔄 **Composição Hierárquica (Herança de Estrutura)**
```java
public class Curso {
    private ArrayList<Turma> turmas; // Curso "tem" Turmas
}

public class Turma {
    private ArrayList<Modalidade> modalidades; // Turma "tem" Modalidades
    private ArrayList<Aluno> alunos;           // Turma "tem" Alunos
}

public class Modalidade {
    private Professor professor; // Modalidade "tem" um Professor
}
```

### 🎯 **Polimorfismo de Métodos**
```java
// Múltiplos construtores da classe Professor
public Professor(String nome, String titulacaoMaxima, String graduacao) { }
public Professor() { }

// Métodos com mesma assinatura em diferentes contextos
public void imprimeCurso()    { } // Em Curso
public void imprimeTurma()    { } // Em Turma
public String retornaAluno()  { } // Em Aluno
public String retornaProfessor() { } // Em Professor
```

### 📦 **Abstração Multinível**
- **Nível 1**: Curso (abstração mais alta)
- **Nível 2**: Turma (abstração intermediária)
- **Nível 3**: Modalidade e Aluno (abstrações específicas)
- **Nível 4**: Professor (entidade especializada)

## 🛠️ Algoritmos e Estruturas Implementadas

### 1. **Algoritmo de Inserção em ArrayList**

```java
public void insereTurma(Turma turma) {
    turmas.add(turma);  // O(1) amortizado
}

public void insereAluno(Aluno aluno) {
    alunos.add(aluno);  // O(1) amortizado
}
```

**Complexidade**: O(1) amortizado  
**Características**:
- Crescimento dinâmico automático
- Sem limite teórico de capacidade
- Feedback automático de sucesso

### 2. **Algoritmo de Remoção por Índice**

```java
public void excluirTurma(int posicao) {
    turmas.remove(posicao);  // O(n)
}

public void excluirAluno(int posicao) {
    alunos.remove(posicao);  // O(n)
}
```

**Complexidade**: O(n) onde n é o tamanho da coleção  
**Características**:
- Busca por posição indexada
- Remoção segura com verificação automática de limites

### 3. **Algoritmo de Impressão com Iteradores**

```java
public void imprimeCurso() {
    System.out.println(endereco);
    for(Turma t: turmas) {           // Enhanced for-each
        System.out.println("==== TURMA ====");
        t.imprimeTurma();             // Chamada polimórfica
    }
}

public void imprimeTurma() {
    for(Modalidade m: modalidades) { // Iteração sobre coleção
        System.out.println(m.retornaModalidade());
    }
    
    for(Aluno a: alunos) {           // Iteração sobre coleção
        System.out.println(a.retornaAluno());
    }
}
```

**Complexidade**: O(n) + O(m) onde n = modalidades, m = alunos  
**Padrão**: Iterator (enhanced for-each)

## 🔐 Sistema de Getters e Setters

### **Classe Aluno**
| Método | Tipo | Acesso |
|--------|------|--------|
| `getMatricula()` | Getter | Privado |
| `setMatricula()` | Setter | Privado |
| `getNome()` | Getter | Privado |
| `setNome()` | Setter | Privado |
| `getCpf()` | Getter | Privado |
| `setCpf()` | Setter | Privado |

### **Classe Professor**
| Método | Tipo | Acesso |
|--------|------|--------|
| `getNome()` | Getter | Privado |
| `setNome()` | Setter | Privado |
| `getTitulacaoMaxima()` | Getter | Privado |
| `setTitulacaoMaxima()` | Setter | Privado |
| `getGraduacao()` | Getter | Privado |
| `setGraduacao()` | Setter | Privado |

### **Classe Modalidade**
| Método | Tipo | Acesso |
|--------|------|--------|
| `getDescricao()` | Getter | Privado |
| `setDescricao()` | Setter | Privado |
| `getProfessor()` | Getter | Privado |
| `setProfessor()` | Setter | Privado |
| `getQuantVagas()` | Getter | Privado |
| `setQuantVagas()` | Setter | Privado |
| `getHorarioInicio()` | Getter | Privado |
| `setHorarioInicio()` | Setter | Privado |
| `getHorarioFim()` | Getter | Privado |
| `setHorarioFim()` | Setter | Privado |

### **Classe Turma**
| Método | Tipo | Acesso |
|--------|------|--------|
| `getModalidades()` | Getter | ArrayList |
| `setModalidades()` | Setter | ArrayList |
| `getAlunos()` | Getter | ArrayList |
| `setAlunos()` | Setter | ArrayList |

### **Classe Curso**
| Método | Tipo | Acesso |
|--------|------|--------|
| `getEndereco()` | Getter | Privado |
| `setEndereco()` | Setter | Privado |
| `getTurmas()` | Getter | ArrayList |
| `setTurmas()` | Setter | ArrayList |

## 💻 Como Executar

### Pré-requisitos
- ☕ Java JDK 8+ instalado
- 💻 IDE (VS Code, IntelliJ, Eclipse) ou terminal

### Passos de Execução

1. **Acesse o diretório do projeto**
```bash
cd Lista3
```

2. **Compile o projeto**
```bash
javac -d bin src/*.java
```

3. **Execute a aplicação**
```bash
java -cp bin App
```

### 🎮 Menu do Sistema

```
==== Universidade do Estado de Minas Gerais ====
1 - Adicionar curso
2 - Adicionar turma no curso
3 - Excluir turma do curso
4 - Adicionar aluno na turma
5 - Adicionar modalidade na turma
6 - Imprimir 1 curso
7 - Imprimir 1 turma
0 - Sair
Digite uma opcao:
```

## 📝 Exemplo de Uso Completo

```
==== Universidade do Estado de Minas Gerais ====
Digite uma opcao: 1

Digite o nome do curso: Engenharia da Computação
Descreva a disciplina da turma: Programação Orientada a Objetos I
Qual o horario de inicio da disciplina: 14
Qual o horario de fim da disciplina: 16
Digite o nome do professor da disciplina: Cristina Valadares
Digite a titulacao maxima do professor: Doutora
Digite a graduacao do professor: Engenharia
Digite a quantidade de vagas da disciplina: 2

==== VAGA 1 ====
Digite a matricula do aluno: 2024001
Digite o nome do aluno: João Silva
Digite o CPF do aluno: 123.456.789-00

==== VAGA 2 ====
Digite a matricula do aluno: 2024002
Digite o nome do aluno: Maria Santos
Digite o CPF do aluno: 987.654.321-00
Numero maximo de vagas atingido!
```

## 🎯 Desafios Técnicos Resolvidos

### 🔧 **Gerenciamento de Buffer de Scanner**
```java
option = reader.nextInt();
reader.nextLine(); // Consome quebra de linha residual após nextInt()
```

### 🛡️ **Gerenciamento Seguro de ArrayLists**
```java
// Verificação de índices antes de acesso
if (posicaoCurso >= 0 && posicaoCurso < curso.size()) {
    Curso c = curso.get(posicaoCurso);
    // Operações seguras
}
```

### 🔄 **Composição Profunda e Segura**
```java
// Acesso a objetos aninhados com null-checks implícitos
Modalidade m = turma.getModalidades().get(0);
Professor p = m.getProfessor();
String nomeProfessor = p.getNome();
```

### 📦 **Padrão de Coleção com ArrayList**
```java
// Collections Framework com type safety
ArrayList<Curso> cursos = new ArrayList<Curso>();
ArrayList<Turma> turmas = new ArrayList<Turma>();
ArrayList<Aluno> alunos = new ArrayList<Aluno>();
```

## 🎓 Competências Desenvolvidas

### 🏗️ **Programação Orientada a Objetos**
- ✅ Composição de objetos complexos
- ✅ Relacionamentos multilíveis
- ✅ Encapsulamento em cadeia
- ✅ Abstração de estruturas hierárquicas
- ✅ Organização em camadas de responsabilidade

### 💾 **Collections Framework Avançado**
- ✅ ArrayList para coleções dinâmicas
- ✅ Iteração com enhanced for-each
- ✅ Operações CRUD completas
- ✅ Type safety com Generics
- ✅ Performance O(1) amortizado para inserção

### 🎮 **Interface de Usuário**
- ✅ Menus interativos e navegáveis
- ✅ Validação de entradas do usuário
- ✅ Feedback claro e informativo
- ✅ Experiência fluida e intuitiva

### 🔧 **Arquitetura de Software**
- ✅ Design de classes coesas
- ✅ Separação de responsabilidades
- ✅ Padrões de composição
- ✅ Modularidade e reusabilidade
- ✅ Escalabilidade para futuros requisitos

## 🔮 Futuras Melhorias Propostas

### 📊 **Funcionalidades de Negócio**
- 💰 **Cálculo de médias**: Sistema de notas e frequência
- 📅 **Calendário acadêmico**: Controle de períodos e datas
- 🔍 **Busca avançada**: Filtros por curso, professor, aluno
- ✏️ **Edição completa**: Modificação de dados existentes
- 📈 **Relatórios**: Estatísticas de alunos e desempenho

### 🎨 **Interface e Usabilidade**
- 🖼️ **Interface gráfica**: Migração para JavaFX ou Swing
- 📱 **Dashboard**: Visão geral do sistema acadêmico
- 🎨 **Temas**: Sistema de cores personalizável
- 📊 **Visualizações**: Gráficos e estatísticas

### 💾 **Persistência e Performance**
- 💿 **Banco de dados**: Integração com MySQL/PostgreSQL
- 📄 **Importação/Exportação**: CSV, JSON, XML
- ⚡ **Otimização**: Indexação de buscas
- 🔐 **Segurança**: Autenticação e autorização

### 🔧 **Padrões de Projeto**
- 🏗️ **MVC Pattern**: Separação completa de camadas
- 🔌 **Singleton**: Gerenciador central da universidade
- 🔗 **Observer**: Notificações de eventos acadêmicos
- 📦 **Factory**: Criação padronizada de objetos

## 📊 Análise de Performance

| Operação | Complexidade | Justificativa |
|----------|-------------|---------------|
| Adicionar curso | O(1) | Inserção ArrayList |
| Adicionar turma | O(1) | Inserção ArrayList |
| Adicionar aluno | O(1) | Inserção ArrayList |
| Remover turma | O(n) | Remoção com shift |
| Imprimir curso | O(n×m) | n turmas × m modalidades/alunos |
| Buscar turma | O(1) | Acesso direto por índice |

## 📚 Estrutura do Projeto

```
Lista3/
├── 📄 README.md              # Este arquivo
├── 📁 src/                   # Código fonte
│   ├── 🎯 App.java          # Classe principal com menu
│   ├── 📚 Curso.java        # Modelo de curso
│   ├── 👥 Turma.java        # Modelo de turma
│   ├── 📖 Modalidade.java   # Modelo de disciplina
│   ├── 👨‍🎓 Aluno.java        # Modelo de aluno
│   └── 👨‍🏫 Professor.java    # Modelo de professor
├── 📁 lib/                   # Dependências externas
└── 📁 bin/                   # Arquivos compilados (.class)
```

## 🤝 Contribuições Acadêmicas

Este projeto foi desenvolvido como parte do curso de **Programação Orientada a Objetos I (POOI)**, lecionado pela Professora **Cristina Maria Valadares de Lima** em **01/11/2025**, com foco especial em:

- 🎯 **Conceitos de Herança**: Relacionamentos hierárquicos entre classes
- 📚 **Composição Complexa**: Estruturas multinível de objetos
- 🔄 **Polimorfismo**: Métodos especializados em diferentes contextos
- 🛡️ **Encapsulamento**: Proteção de dados com getters e setters
- 📦 **Collections**: Uso avançado de ArrayList e iteradores
- 🏗️ **Design**: Arquitetura escalável e bem organizada

## 🎓 Conceitos Principais da Aula de Herança

### 🏛️ **O que é Herança em POO?**

Herança é um mecanismo que permite que uma classe **herde** características (atributos e métodos) de outra classe. No entanto, este projeto implementa **composição** (relacionamento "tem um") em vez de herança clássica (relacionamento "é um"), o que é frequentemente a melhor prática para estruturas como estas.

### 🔗 **Relacionamentos Implementados**

1. **Composição 1:n (Um para Muitos)**
   - `Curso` contém múltiplas `Turma`s
   - `Turma` contém múltiplas `Modalidade`s
   - `Turma` contém múltiplos `Aluno`s

2. **Composição 1:1 (Um para Um)**
   - `Modalidade` contém um `Professor`

3. **Reusabilidade de Código**
   - Classes especializadas (Aluno, Professor, Modalidade)
   - Métodos reutilizáveis em diferentes contextos

### 🎯 **Por Que Composição em Vez de Herança?**

> *"Favoreça composição sobre herança"* — Gang of Four

Este projeto demonstra por que composição é frequentemente melhor:

- **Flexibilidade**: Um `Aluno` não é um `Professor` (não há hierarquia "é um")
- **Modularidade**: Cada classe é independente e reutilizável
- **Manutenibilidade**: Mudanças em uma classe não afetam as outras
- **Escalabilidade**: Fácil adicionar novos tipos de relacionamentos

## 📖 Referências e Conceitos Relacionados

### **Padrões de Design Aplicados**
- **Composite Pattern**: Estrutura hierárquica de Curso → Turma → Modalidade/Aluno
- **Strategy Pattern**: Diferentes tipos de modalidades poderiam ter estratégias diferentes
- **Repository Pattern**: ArrayList como repositório de dados

### **Princípios SOLID**
- **Single Responsibility**: Cada classe tem um propósito único
- **Open/Closed**: Classes abertas para extensão (novos tipos de turmas)
- **Liskov Substitution**: Diferentes tipos de alunos/professores são substituíveis
- **Interface Segregation**: Interfaces focadas em funcionalidades específicas
- **Dependency Inversion**: Depender de abstrações, não de implementações concretas

### **Collections Framework Java**
- **ArrayList**: Implementação dinâmica de array
- **Type Safety**: Uso de Generics `ArrayList<Tipo>`
- **Iterator Pattern**: Iteração com enhanced for-each
- **Bulk Operations**: Operações eficientes em coleções

## 🎓 Conclusão Pedagógica

O **Sistema de Gestão Acadêmica** representa um avanço significativo no aprendizado de POO, demonstrando:

- 🎯 **Complexidade Apropriada**: Problema real de instituição de ensino
- 🔧 **Composição Efetiva**: Múltiplos níveis de relacionamentos
- 📚 **Escalabilidade**: Fácil adicionar novos cursos, turmas e alunos
- 🏗️ **Arquitetura Limpa**: Separação clara de responsabilidades
- 💾 **Collections Avançadas**: Uso efetivo de ArrayList e iteradores
- 🔐 **Encapsulamento**: Proteção de dados com getters e setters

Este projeto prepara os estudantes para desafios ainda mais complexos, consolidando os fundamentos essenciais da programação orientada a objetos através de um exemplo prático e relevante ao contexto acadêmico.

---

<div align="center">

**💻 Desenvolvido com ❤️ em Java**

**Programação Orientada a Objetos I (POOI)**  
*Professora: Cristina Maria Valadares de Lima*  
*Data da aula: 01/11/2025*

*"A verdadeira força da programação orientada a objetos não está em usar herança em tudo, mas em saber quando usar composição"*

</div>
