# 📚 Sistema de Livraria (Java)

Este é um projeto simples desenvolvido em Java que simula o funcionamento básico de uma livraria, permitindo visualizar livros e interagir com operações de empréstimo e devolução via terminal.

## 🚀 Objetivo

O objetivo deste projeto é praticar conceitos fundamentais de programação, especialmente:

- Programação Orientada a Objetos (POO)
- Criação e uso de classes
- Manipulação de arrays
- Entrada de dados com `Scanner`
- Estruturas condicionais (`if/else`)

## 🛠️ Tecnologias utilizadas

- Java

## 📂 Estrutura do projeto

O projeto possui duas classes principais:

### 📖 Classe `Livro`

Responsável por representar um livro no sistema.

**Atributos:**
- `titulo`
- `autor`
- `ano`
- `categoria`
- `emprestado` (boolean)
- `posicao` (identificador do livro)

**Métodos:**
- `listagem()` → exibe os dados do livro
- `emprestado()` → informa se o livro está disponível ou não
- Getters e Setters básicos

---

### 🖥️ Classe `Main`

Responsável pela execução do sistema.

**Funcionalidades:**
- Criação de um array fixo com 5 livros
- Exibição de todos os livros cadastrados
- Interação com o usuário via terminal:
  - Escolher entre **devolver** ou **pegar emprestado**
  - Selecionar um livro com base na posição
- Retorno de mensagens conforme a ação escolhida

## 💡 Como funciona

Ao executar o programa:

1. Todos os livros são exibidos com suas informações
2. O sistema pergunta se o usuário deseja:
   - Devolver um livro
   - Pegar um livro emprestado
3. Dependendo da escolha:
   - O usuário digita o nome do livro (devolução)
   - Ou informa a posição do livro (empréstimo)
4. O sistema responde com uma mensagem simples confirmando a ação

## ▶️ Como executar

1. Clone o repositório:

```bash
git clone https://github.com/Agathapsm/Projeto_Livraria.git
