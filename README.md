# Projeto Pessoa Física e Pessoa Jurídica

Sistema Java para cadastro de Pessoas Físicas e Pessoas Jurídicas utilizando conceitos de Orientação a Objetos.

## 📋 Sobre o Projeto

Este é um projeto educacional que demonstra a aplicação de herança, interfaces e polimorfismo em Java. O sistema permite criar e gerenciar cadastros de pessoas físicas (com CPF) e pessoas jurídicas (com CNPJ e nome da empresa).

## 🏗️ Estrutura de Arquivos

```
tarefaPFJ/
├── src/
│   ├── App.java              # Classe principal
│   ├── Pessoas.java          # Classe abstrata base
│   ├── PessoaFisica.java     # Classe para pessoa física
│   ├── PessoaJuridica.java   # Classe para pessoa jurídica
│   ├── IPessoaFisica.java    # Interface pessoa física
│   └── IPessoaJuridica.java  # Interface pessoa jurídica
├── bin/                      # Arquivos compilados (.class)
├── lib/                      # Bibliotecas externas
└── .vscode/
    └── settings.json         # Configurações do projeto
```

## 🎯 Classes e Interfaces

### Pessoas
Classe abstrata com atributos comuns:
- `nome` (String)
- `idade` (Number)

### PessoaFisica
Herda de `Pessoas` e implementa `IPessoaFisica`
- Atributo adicional: `cpf`
- Método: `exibirDadosPF()`

### PessoaJuridica
Herda de `Pessoas` e implementa `IPessoaJuridica`
- Atributos adicionais: `cnpj`, `nomeEmpresa`
- Método: `exibirDadosPJ()`

### Interfaces
- `IPessoaFisica`: Define métodos para CPF
- `IPessoaJuridica`: Define métodos para CNPJ e nome da empresa

## 🚀 Como Executar

1. **Compilar o projeto:**
```bash
javac -d bin src/*.java
```

2. **Executar a aplicação:**
```bash
java -cp bin App
```

## 💻 Exemplo de Saída

```
=== Pessoa Física ===
Nome: João
Idade: 30
CPF: 123.456.789-00

=== Pessoa Jurídica ===
Nome: alex
Nome da Empresa: A Lex Corp
CNPJ: 12.345.678/0001-99
```

## 📝 Código de Exemplo

```java
// Criando uma Pessoa Física
PessoaFisica pf = new PessoaFisica();
pf.setNome("João");
pf.setIdade(30);
pf.setCpf("123.456.789-00");
pf.exibirDadosPF();

// Criando uma Pessoa Jurídica
PessoaJuridica pj = new PessoaJuridica();
pj.setNome("alex");
pj.setNomeEmpresa("A Lex Corp");
pj.setCnpj("12.345.678/0001-99");
pj.exibirDadosPJ();
```

## ⚙️ Requisitos

- Java JDK 8 ou superior
- Visual Studio Code
- Extension Pack for Java (recomendado)

## 📚 Conceitos de POO Aplicados

- ✅ **Herança**: `PessoaFisica` e `PessoaJuridica` herdam de `Pessoas`
- ✅ **Abstração**: Classe `Pessoas` é abstrata
- ✅ **Interface**: `IPessoaFisica` e `IPessoaJuridica`
- ✅ **Encapsulamento**: Atributos privados com getters e setters
- ✅ **Polimorfismo**: Métodos implementados de diferentes formas

## 🔧 Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## 📦 Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).

---

**Nota**: Este é um projeto de estudo desenvolvido para prática de conceitos de Orientação a Objetos em Java - EBAC Backend.
