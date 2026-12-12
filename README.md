# CineLog

Aplicacao de console em Java para cadastrar filmes e manter uma lista de favoritos.
Os dados ficam so na memoria (HashMap) e somem quando o programa fecha.

## Requisitos

- JDK 8 ou superior (nao precisa de nenhuma biblioteca externa)

## Como compilar

Dentro da pasta do projeto:

```
javac *.java
```

## Como executar

```
java Main
```

## Menu

| Opcao | O que faz |
|-------|-----------|
| 1 | Cadastrar filme |
| 2 | Listar todos os filmes |
| 3 | Buscar filme por ID |
| 4 | Editar filme (Enter mantem o valor atual) |
| 5 | Remover filme (pede confirmacao S/N) |
| 6 | Ver favoritos |
| 7 | Adicionar favorito(s), ex: `1, 3, 7` |
| 8 | Remover dos favoritos |
| 0 | Sair |

## Classes

- `Movie` - dados do filme
- `MovieRepository` - guarda os filmes no HashMap (CRUD)
- `FavoritesService` - guarda os IDs favoritos em um Set
- `MenuHandler` - menu e leitura do teclado
- `Main` - inicia o programa
