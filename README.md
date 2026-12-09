# Bridge — Categorias e Gêneros de Publicações

## 📚 Sobre o projeto

Este projeto foi desenvolvido como parte das atividades práticas da disciplina de **Arquitetura de Projeto de Software**, durante a graduação em Engenharia de Software na Universidade de Vassouras.

A aplicação representa diferentes tipos de publicações, como livros, revistas e artigos, que podem ser associados a diferentes gêneros, como terror, romance e ficção.

## 💡 O que é o Bridge?

O **Bridge (Ponte)** é um padrão de projeto estrutural que permite separar uma abstração de sua implementação, fazendo com que ambas possam evoluir independentemente.

Seu objetivo é evitar o crescimento excessivo de subclasses quando existem diferentes características que podem ser combinadas. Dessa forma, o padrão permite que duas estruturas independentes sejam relacionadas por meio de composição.

## ⚙️ Como funciona a implementação?

Neste projeto, o padrão Bridge separa as categorias das publicações dos seus respectivos gêneros.

A implementação possui os seguintes elementos:

- **Categoria:** classe abstrata que representa a abstração principal. Mantém uma referência à interface `Genero` e define o método abstrato `nome()`.
- **Genero:** interface que representa a implementação, definindo o método `nomeGenero()`.
- **Livro:** classe que estende `Categoria` e representa uma publicação do tipo livro.
- **Revista:** classe que estende `Categoria` e representa uma publicação do tipo revista.
- **Artigo:** classe que estende `Categoria` e representa uma publicação do tipo artigo.
- **Terror:** implementação de `Genero` que representa o gênero terror.
- **Romance:** implementação de `Genero` que representa o gênero romance.
- **Ficcao:** implementação de `Genero` que representa o gênero ficção.

A classe `Categoria` recebe um objeto do tipo `Genero` por meio do construtor, estabelecendo a ponte entre as duas estruturas.

Além disso, o método `setGenero()` permite alterar o gênero de uma publicação após sua criação.

Dessa forma, é possível combinar diferentes categorias e gêneros sem precisar criar classes específicas para cada combinação.

## 🧪 Testes

O projeto possui testes automatizados utilizando **JUnit 5**, verificando as combinações entre categorias e gêneros.

São contemplados os seguintes cenários:

- Artigo com gênero terror, romance e ficção.
- Livro com gênero terror, romance e ficção.
- Revista com gênero terror, romance e ficção.

Os testes verificam se cada categoria retorna corretamente seu nome e se o gênero associado retorna a identificação esperada.

## 🛠️ Tecnologias utilizadas

- Java
- JUnit 5
- Programação Orientada a Objetos****
