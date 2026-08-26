# ProjetoHospital — Sistema de Gestão Hospitalar

Trabalho da disciplina de Programação de Scripts — Java Moderno e Programação Funcional.

## Integrantes

- Lorran Nascimento Dias
- Vinicius Pacheco Marques Ribeiro

## Sobre o projeto

Sistema de console para triagem hospitalar. A ideia era usar o máximo possível dos recursos de Java moderno vistos em aula: records para modelar o paciente, streams para todo o processamento de dados, Optional no lugar de checagem de null, e switch expression no menu.

Estrutura:

```
ProjetoHospital/
├── README.md
└── src/
    ├── NivelEmergencia.java   # Enum: LEVE, MODERADO, URGENTE, CRITICO
    ├── Paciente.java          # Record com validação no construtor compacto
    ├── Hospital.java          # Regras de negócio, tudo com Streams
    └── GestorHospitalar.java  # Menu no console
```

## Como executar

Precisa de JDK 17+ (usamos records e switch expressions).

```bash
# Compilar
javac -d out src/*.java

# Executar
java -cp out GestorHospitalar
```

## Funcionalidades

| Opção | Descrição |
|-------|-----------|
| 1 | Admitir Paciente — cadastro com validação de nome e idade |
| 2 | Relatório de Triagem — pacientes URGENTE ou CRITICO, ordenados por idade decrescente |
| 3 | Painel de Estatísticas — média de idade dos críticos e total de segurados |
| 4 | Buscar Caso de Risco — paciente mais idoso, via Optional + ifPresentOrElse |
| 5 | Sair |

## Implementação

O `Paciente` é um record com validação no construtor compacto: idade negativa ou nome vazio/nulo lançam `IllegalArgumentException`, então não tem como existir um paciente inválido no sistema.

Na classe `Hospital`, tudo é feito com streams, sem laços tradicionais processando as coleções (o único `while` do projeto é o do menu, que só controla quando o programa encerra):

- `listarEmergenciais()` filtra por `EnumSet.of(URGENTE, CRITICO)` e ordena por idade decrescente com `Comparator.comparingInt(Paciente::idade).reversed()`.
- `calcularMediaIdadeCriticos()` usa `mapToInt(Paciente::idade).average()`, retornando `OptionalDouble` — não precisa tratar divisão por zero na mão quando não há críticos.
- `buscarPacienteMaisIdoso()` usa `stream().max(...)`, retornando `Optional<Paciente>`, consumido no console com `ifPresentOrElse`.
- `contarSegurados()` é só `filter(Paciente::possuiPlano).count()`.

O menu do `GestorHospitalar` usa switch expression com `yield` para decidir quando o loop principal deve parar.

## Dificuldades

- **Ordenar decrescente com int**: `Comparator.comparingInt` já vem crescente, então precisamos lembrar de encadear `.reversed()`.
- **Lista vazia nos cálculos**: média de idade e paciente mais idoso podem não existir se a lista estiver vazia. Resolvemos com `OptionalDouble`/`Optional` e `ifPresentOrElse`, sem precisar de `if (x != null)` espalhado pelo código.
- **Validação em record**: demorou um pouco pra entender que no construtor compacto a atribuição dos campos é implícita, então a validação (e o `trim()` do nome) precisa acontecer antes disso.
- **Entrada do usuário**: `Integer.parseInt` e `NivelEmergencia.valueOf` estouram exceção com entrada errada, então colocamos tudo dentro de try/catch pra não derrubar o programa com uma opção digitada errada.

## Tecnologias

Java 17+ (Records, Switch Expressions, Streams API, Optional).
