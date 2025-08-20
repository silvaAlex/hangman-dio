# 🎮 Jogo da Forca em Java (POO)

Este é um projeto de **Jogo da Forca** desenvolvido em **Java**, com foco em **Programação Orientada a Objetos (POO)** e organizado como um projeto **Gradle**. O jogo é executado via **console** e simula a experiência clássica de adivinhação de palavras, com representação gráfica simplificada da forca, controle de tentativas e tratamento de exceções personalizadas.

---

## 📁 Estrutura do Projeto

```plaintext
Hangman/
│
├── build.gradle
├── settings.gradle
├── src/
│ └── main/
│ └── java/
│ ├── Model/
│ │ ├── HangmanChar.java
│ │ ├── HangmanGame.java
│ │ └── HangmanGameStatus.java
│ │
│ ├── Exceptions/
│ │ ├── GameIsFinishedException.java
│ │ └── LetterAlreadyInputtedException.java
│ │
│ └── Main.java
```
---

---

## 🧱 Visão Geral das Classes

### 📦 `Model`

- **`HangmanChar`**  
  Representa um caractere da palavra secreta, controlando se ele foi adivinhado.

- **`HangmanGame`**  
  Lida com toda a lógica do jogo: tentativa de letras, verificação de vitória/derrota, número de erros e estado atual.

- **`HangmanGameStatus` (enum)**  
  Enumeração com os estados possíveis do jogo:  
  - `PENDING`  
  - `WON`  
  - `LOST`

### 📦 `Exceptions`

- **`GameIsFinishedException`**  
  Lançada quando o usuário tenta jogar após o fim da partida.

- **`LetterAlreadyInputtedException`**  
  Lançada quando uma letra já tentada é digitada novamente.

### 📄 `Main.java`

Classe de entrada do programa, responsável por iniciar o jogo e interagir com o usuário no console.

---

## ▶️ Como Executar

### ✅ Pré-requisitos
- Java 21
- Gradle (localmente ou via wrapper)

### 🔧 Compilação e Execução

1. Clone ou baixe o projeto:
   ```bash
   git clone https://github.com/silvaalex/hangman-dio.git
   cd hangman-dio
    ```
2. Compile e execute com o Gradle Wrapper:
    ```bash
    ./gradlew run
    ```
    ou se estiver no Windows:
    ```bash
    gradlew.bat run
    ```
    Certifique-se de que o método main está corretamente definido na classe Main.java.
## 💡 Conceitos de POO Utilizados
- Encapsulamento – Cada responsabilidade está isolada em sua própria classe.
- Abstração – Componentes como o jogo, letras e estados são modelados como entidades distintas.
- Tratamento de Exceções – Uso de exceções personalizadas para regras específicas do jogo.
- Enumerações – Para controlar estados possíveis do jogo de forma clara e segura.

