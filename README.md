# Sistema de Biblioteca

## 1. Sobre o projeto

O Sistema de Biblioteca é uma aplicação desenvolvida com Spring Boot, que permite realizar o gerenciamento de livros, autores e categorias.

O sistema utiliza operações de cadastro, consulta, edição e exclusão (CRUD), além de relacionamentos entre as entidades.

## 2. Tecnologias utilizadas

- Java
- Spring Boot
- Spring Data JPA
- Thymeleaf
- Banco de dados H2
- Maven

## 3. Como executar o projeto

1. Baixe ou clone este repositório
2. Abra o projeto no IntelliJ IDEA
3. Aguarde o Maven carregar as dependências
4. Localize a classe principal da aplicação, que contém a anotação `@SpringBootApplication`
5. Execute o método `main`
6. Após iniciar a aplicação, acesse pelo navegador:

   `http://localhost:8088`

## 4. Como utilizar o sistema

### Autores

Na tela de autores, é possível:

- Cadastrar novos autores
- Visualizar os autores cadastrados
- Editar informações dos autores
- Excluir autores que não estejam associados a livros

### Categorias

Na tela de categorias, é possível:

- Cadastrar novas categorias
- Visualizar as categorias cadastradas
- Editar categorias existentes
- Excluir categorias que não estejam associadas a livros

### Livros

Na tela de livros, é possível:

- Cadastrar novos livros
- Informar o título e o ISBN
- Selecionar um autor já cadastrado
- Selecionar uma categoria já cadastrada
- Visualizar os livros cadastrados
- Editar as informações dos livros
- Excluir livros

**Observação:** para cadastrar um livro, é necessário que já exista pelo menos um autor e uma categoria cadastrados.

## 5. Relacionamento entre as entidades

Um livro possui relacionamento com um autor e uma categoria, utilizando `ManyToOne`.

Dessa forma, um mesmo autor pode estar associado a vários livros, assim como uma mesma categoria pode ser utilizada por vários livros.

O banco de dados também impede a exclusão de autores e categorias que estejam sendo utilizados por livros, preservando a integridade dos dados.

## 6. Casos de teste

Nesta seção será disponibilizado o planejamento dos casos de teste realizados para verificar o funcionamento do sistema.

**Arquivo de casos de teste:**

- https://docs.google.com/spreadsheets/d/1IISteib5NgnxhJrPFotwB4WS0nuTjFbw9pu2zKmfyDA/edit?usp=sharing

Os testes contemplam operações de cadastro, listagem, edição, exclusão, validação de campos e integridade dos relacionamentos.

## 7. Desenvolvedor

Projeto desenvolvido como atividade acadêmica na matéria de `Desenvolvimento Web com MVC` para estudo e aplicação dos conceitos de desenvolvimento web com Spring Boot.