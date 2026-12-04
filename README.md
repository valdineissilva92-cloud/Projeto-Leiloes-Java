
# Projeto Leilões Java

## Descrição

Sistema informatizado desenvolvido para uma casa de leilões, com funcionalidades de cadastro e listagem de produtos.

O projeto tem como objetivo auxiliar no gerenciamento dos produtos utilizados nas rotinas de uma casa de leilões.

## Tecnologias utilizadas

- Java
- MySQL
- Git
- GitHub
- NetBeans IDE

## Banco de dados

O projeto utiliza o banco de dados MySQL. O script de criação e inserção de dados está disponível no arquivo `uc11.sql`.

## Versionamento

O projeto é versionado utilizando Git e hospedado no GitHub.

## Como preparar o banco de dados

1. No MySQL Workbench, crie o schema `uc11`.
2. Abra e execute o arquivo `uc11.sql` dentro desse schema.
3. A configuração padrão da aplicação utiliza MySQL em `localhost:3306`, usuário `root` e senha vazia.
4. Se o MySQL utilizar outras credenciais, configure as propriedades da JVM `db.user` e `db.password` antes de iniciar a aplicação.

## Como executar

Abra o projeto no Apache NetBeans e execute-o. A classe principal configurada é `cadastroVIEW`. O projeto utiliza os conectores MySQL incluídos na pasta `lib`.
