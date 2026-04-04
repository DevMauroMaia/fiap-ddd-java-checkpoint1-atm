# FIAP Bank ATM

Projeto Java de console que simula operações bancárias básicas em um caixa eletrônico.

O sistema permite:

- cadastrar um cliente
- definir uma senha forte
- autenticar o acesso com até 3 tentativas
- consultar saldo
- realizar depósito
- realizar saque

## Estrutura

O projeto está organizado em camadas simples:

- `src/fiapbank/Main.java`
  Responsável pelo fluxo principal da aplicação e pelo menu interativo.

- `src/fiapbank/model/Cliente.java`
  Representa o cliente e concentra a validação de senha.

- `src/fiapbank/model/Conta.java`
  Representa a conta e contém as regras de depósito, saque e saldo.

- `src/fiapbank/service/AutenticacaoService.java`
  Controla o cadastro e a autenticação da senha.

- `src/fiapbank/service/ContaService.java`
  Faz a ponte entre a entrada do usuário no console e as operações da conta.

- `src/fiapbank/TestRunner.java`
  Executa testes simples da aplicação sem dependências externas.

## Regras de negócio

- A senha deve ter no mínimo 8 caracteres.
- A senha deve conter pelo menos:
  - 1 letra maiúscula
  - 1 letra minúscula
  - 1 número
  - 1 caractere especial
- O acesso é bloqueado após 3 tentativas incorretas de senha.
- Depósitos aceitam apenas valores maiores que zero.
- Saques aceitam apenas valores maiores que zero.
- Saques não podem ultrapassar o saldo disponível.

## Requisitos

- Java JDK 8 ou superior
- Terminal ou prompt com suporte a `javac` e `java`

## Como compilar

No diretório raiz do projeto, execute:

```powershell
javac -d bin src/fiapbank/Main.java src/fiapbank/TestRunner.java src/fiapbank/model/Cliente.java src/fiapbank/model/Conta.java src/fiapbank/service/AutenticacaoService.java src/fiapbank/service/ContaService.java
```

## Como executar a aplicação

```powershell
java -cp bin fiapbank.Main
```

## Como executar os testes

```powershell
java -cp bin fiapbank.TestRunner
```

Saída esperada:

```text
Resultado: 7/7 testes aprovados.
```

## Exemplo de uso

1. Informe o nome do cliente.
2. Cadastre uma senha forte.
3. Faça login com a senha cadastrada.
4. Escolha uma opção no menu:
   - consultar saldo
   - depositar
   - sacar
   - sair

## Melhorias futuras

- adicionar testes com JUnit
- separar melhor camadas de domínio e aplicação
- adicionar transferência entre contas
- persistir clientes e contas
- tratar moeda com `BigDecimal`

## Autor

Projeto acadêmico para simulação de ATM em Java.
