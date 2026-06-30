# LIVRARIA GEEK+

Aplicacao Java de console para gerenciamento de produtos de leitura (Livros e Historias em Quadrinhos), com menu interativo e operacoes CRUD em memoria.

## Objetivo do projeto

Este projeto simula o controle de produtos de uma livraria geek, permitindo:

- cadastrar produtos
- listar todos os produtos
- buscar produto por titulo
- atualizar dados de um produto
- excluir produto com confirmacao

A estrutura segue separacao em camadas (menu, controller, repository e model), com foco em orientacao a objetos.

## Funcionalidades

### 1. Cadastro de produto
Permite cadastrar dois tipos:

- Historia em Quadrinhos (tipo 1)
- Livro (tipo 2)

Campos comuns:

- titulo
- autor
- idioma
- editora
- preco

Campos especificos:

- HQ: cores (Colorido ou Preto e Branco)
- Livro: midia (Fisica ou Digital)

### 2. Listagem de produtos
Exibe todos os produtos armazenados na colecao em memoria, mostrando:

- dados comuns (titulo, autor, idioma, editora, tipo, preco)
- dado especifico do tipo (midia ou cores)

### 3. Busca por titulo
Consulta um produto pelo titulo informado e mostra seus dados formatados no console.

### 4. Atualizacao de produto
Atualiza produto existente por titulo, com suporte a manter valor atual pressionando ENTER nos campos opcionais.

### 5. Exclusao de produto
Exclui produto por titulo com confirmacao explicita (`S/N`).

### 6. Dados de teste iniciais
Ao iniciar o programa, dois produtos sao cadastrados automaticamente para facilitar testes:

- Entendendo Algoritmos (Livro)
- Maus (HQ)

## Tecnologias e conceitos utilizados

- Java (aplicacao console)
- Java Collections (`List`, `ArrayList`)
- `Optional` para retorno seguro em buscas
- Interface para contrato de repositorio (`LeituraRepository`)
- Heranca e polimorfismo (`Leitura`, `Livro`, `HistoriaEmQuadrinhos`)
- Encapsulamento com getters e setters
- ANSI escape codes para coloracao do terminal (`Cores`)

## Estrutura do projeto

```text
performanceGoalCheck01/
  src/
    controller/
      LeituraController.java
    decoracao/
      util/
        Cores.java
    model/
      Leitura.java
      Livro.java
      HistoriaEmQuadrinhos.java
    performanceGoalCheck01/
      Menu.java
    repository/
      LeituraRepository.java
    module-info.java
  bin/
```

## Arquitetura por camadas

- `Menu`: interface de entrada e fluxo da aplicacao (interacao com usuario)
- `LeituraController`: regras de negocio e manipulacao da colecao
- `LeituraRepository`: contrato das operacoes CRUD
- `model`: entidades de dominio e especializacoes
- `Cores`: utilitario para estilos visuais no terminal

## Como executar

## Pre-requisitos

- JDK 17 ou superior
- Terminal com suporte a Java

## Compilar
No diretorio raiz do projeto (`performanceGoalCheck01`):

```bash
javac -d bin src/decoracao/util/Cores.java src/model/Leitura.java src/model/Livro.java src/model/HistoriaEmQuadrinhos.java src/repository/LeituraRepository.java src/controller/LeituraController.java src/performanceGoalCheck01/Menu.java
```

Opcionalmente, voce pode compilar todos os arquivos `.java` de `src`.

## Executar

```bash
java -cp bin performanceGoalCheck01.Menu
```

## Fluxo do menu

Ao executar, o menu principal apresenta as opcoes:

- `1` Cadastrar Produto
- `2` Listar todos os Produtos
- `3` Buscar Produto por ID (titulo)
- `4` Atualizar Dados do Produto
- `5` Apagar Produto
- `0` Sair

## Observacoes importantes

- A persistencia e em memoria (nao utiliza banco de dados).
- Ao encerrar a aplicacao, os dados cadastrados em execucao sao perdidos.
- A busca por titulo no controller e case-insensitive.
- Em alguns terminais Windows, caracteres acentuados podem aparecer com codificacao incorreta no output.

## Possiveis melhorias futuras

- persistencia em arquivo ou banco de dados
- validacao de entrada (evitar `NumberFormatException`)
- evitar duplicidade de titulos
- incluir identificador numerico real para produto
- criar testes unitarios para controller e models
- melhorar internacionalizacao e codificacao de saida no console

## Autor

Projeto base desenvolvido por Felipe Oliveira Lopes (conforme assinatura exibida no menu Sobre).
