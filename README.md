# Controle Financeiro

Sistema de finanças pessoais com login, no terminal.

## O que faz

- Criar conta e entrar com usuário e senha
- Adicionar receitas e despesas, ver extrato e saldo, excluir lançamentos
- Os dados de cada usuário ficam salvos em arquivos .txt

## Como rodar

Precisa do Java 17 ou mais novo. Dentro desta pasta:

```
javac *.java
java Main
```

## Conceitos usados

- Classes, ArrayList, leitura e escrita de arquivos

## O que quero melhorar

- A senha é salva em texto puro, o que não é seguro: o próximo passo é usar hash
- Usar BigDecimal no lugar de double para valores em dinheiro
- Trocar os arquivos por um banco de dados
