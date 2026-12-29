# Sistema de Hotel

Aplicação de console em Java para gerenciar os quartos de um hotel: cadastrar, listar, reservar e cancelar reservas. Projeto de curso, feito para praticar orientação a objetos.

## Requisitos

- **JDK 17 ou superior** (confira com `java -version` e `javac -version`)
- **Git**, para clonar o repositório
- **Maven** (opcional)

O projeto não usa bibliotecas externas nem banco de dados.

## Como executar

Clone o repositório e entre na pasta `hotel`:

```bash
git clone https://github.com/Paulo-Borges/SistemaHotel.git
cd SistemaHotel/hotel
```

### Opção 1: somente com o JDK

```bash
javac -encoding UTF-8 -d out src/main/java/com/sistema/*.java
java -cp out com.sistema.Main
```

No Windows, use o PowerShell ou o Git Bash.

### Opção 2: com Maven

```bash
mvn compile
java -cp target/classes com.sistema.Main
```

### Opção 3: pela IDE

Abra a pasta `hotel` no VS Code (com o Extension Pack for Java), IntelliJ IDEA ou Eclipse e execute a classe `Main`.

## Como usar

Digite o número da opção e pressione Enter:

| Opção | Ação |
|-------|------|
| 1 | Cadastrar um quarto (número e tipo: simples, duplo ou luxo) |
| 2 | Listar os quartos e a disponibilidade de cada um |
| 3 | Reservar um quarto pelo número |
| 4 | Cancelar uma reserva |
| 0 | Sair |

### Roteiro de teste

1. Digite `1`, depois `101` e `1` para cadastrar o quarto 101 como simples.
2. Digite `2`: o quarto aparece como `Disponivel`.
3. Digite `3` e depois `101`: aparece `Quarto reservado!`.
4. Digite `3` e `101` de novo: aparece `Quarto indisponivel!`.
5. Digite `3` e depois `999`: aparece `Quarto não encontrado`.
6. Digite `4` e depois `101`: aparece `Reserva cancelada!`.
7. Digite `1`, depois `101` e `1`: aparece `Quarto já cadastrado!`.
8. Digite `abc`: o programa avisa que a entrada é inválida e pede um número.
9. Digite `0` para sair.

## Limitações conhecidas

- Os dados ficam só na memória e se perdem ao fechar o programa.

Se os acentos aparecerem trocados no terminal do Windows, execute `chcp 65001` e use `java "-Dstdout.encoding=UTF-8" -cp out com.sistema.Main` (JDK 19 ou superior). Isso afeta apenas a exibição.

## Estrutura

```
hotel/
├── pom.xml
└── src/main/java/com/sistema/
    ├── Main.java     # menu e leitura das opções
    ├── Hotel.java    # lista de quartos e reservas
    └── Quarto.java   # número, tipo e disponibilidade
```
