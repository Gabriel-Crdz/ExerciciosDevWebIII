# Sistema de Gerenciamento de Restaurante

## Descrição

Este projeto consiste em um sistema web para gerenciamento de restaurante desenvolvido utilizando Spring Boot e PostgreSQL. O objetivo é centralizar o controle de clientes, produtos, mesas e pedidos em uma única aplicação, permitindo que funcionários realizem o gerenciamento do restaurante por meio de uma interface web.
Além das operações de cadastro e consulta, o sistema implementa autenticação de usuários, controle de acesso, validações de dados e relacionamento entre entidades, simulando situações encontradas em sistemas reais de gestão comercial.

## Tecnologias Utilizadas

* Java 21
* Spring Boot
* Spring MVC
* Spring Data JPA
* Spring Security
* Thymeleaf
* Maven
* PostgreSQL

## Processo de Desenvolvimento

O projeto foi desenvolvido utilizando a arquitetura MVC (Model-View-Controller), separando a aplicação em camadas de controle, serviço, repositório e modelo.

As funcionalidades foram implementadas gradualmente, iniciando pela estrutura base do sistema e posteriormente pelos módulos de autenticação, clientes, produtos, mesas e pedidos.

## Funcionalidades Implementadas

### Autenticação

* Login de usuários
* Logout
* Criação automática de administrador através da rota `/criar-admin`

### Clientes

* Cadastro de clientes
* Listagem de clientes
* Edição de clientes
* Busca com filtros 

### Funcionarios
* Cadastro de funcionarios
* Listagem de funcionarios
* Edição de funcionarios 

### Produtos

* Cadastro de produtos
* Edição de produtos
* Exclusão de produtos
* Listagem de produtos
* Busca por nome e categoria

### Mesas

* Cadastro de mesas
* Edição de mesas
* Exclusão de mesas
* Listagem de mesas
* Busca por número e status

### Pedidos

* Criação de pedidos
* Associação entre cliente, mesa e produtos
* Cálculo automático do valor total
* Cálculo do valor por pessoa
* Controle de status do pedido
* Consulta de pedidos

## Modelagem do Sistema

A entidade central da aplicação é o Pedido, responsável por conectar os demais módulos do sistema.

- Um Cliente pode possuir vários Pedidos.
- Uma Mesa pode receber vários Pedidos ao longo do tempo.
- Um Pedido pode conter vários Produtos.
- Um Produto pode estar presente em vários Pedidos.

Esses relacionamentos foram implementados utilizando as anotações `@ManyToOne` e `@ManyToMany` do JPA.


Cliente 1 ------ N Pedido 1 ------ N  ItemPedido N ------ 1 Produto
                    N
                    |
                    |
                    |
                    1
                  Mesa

## Principais Rotas do Sistema

### Publicas

| Método | Rota | Descrição                         |
| ------ | ---- | --------------------------------- |
| GET    | `/`  | Exibe a página inicial do sistema |
| GET    | `/login`  | Exibe a tela de login             |
| POST   | `/logar`  | Realiza a autenticação do usuário |
| GET    | `/logout` | Encerra a sessão do usuário       |

---

### Sessão Cliente

#### Conta

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/cliente/cadastro` | Formulário de cadastro |
| POST | `/cliente/salvar` | Cadastra um cliente |
| GET | `/cliente/home` | Página inicial do cliente |
| GET | `/cliente/perfil` | Visualiza o perfil |
| GET | `/cliente/editar` | Formulário de edição |
| POST | `/cliente/atualizar` | Atualiza os dados do perfil |

#### Pedidos

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/cliente/pedidos` | Lista os pedidos do cliente |
| GET | `/cliente/pedidos/cadastrar` | Formulário para novo pedido |
| POST | `/cliente/pedidos/salvar` | Realiza um novo pedido |

---

### Sessão Funcionario

#### Home

| Método | Rota                 | Descrição                     |
| ------ | ---------------------| ----------------------------- |
| GET    | `/funcionario/home`  | Pagina inicial do Funcionario |

#### Clientes

| Método | Rota                       | Descrição                           |
| ------ | ---------------------      | ----------------------------------- |
| GET    | `/clientes`                | Lista todos os clientes cadastrados |
| GET    | `/clientes/cadastrar`      | Exibe o formulário de cadastro      |
| POST   | `/clientes/salvar`         | Salva um novo cliente               |
| GET    | `/clientes/editar/{id}`    | Edita cliente                       |
| POST   | `/clientes/atualizar/{id}` | Atualiza cliente                    |
| POST   | `/clientes/remover/{id}`   | Remove cliente                      |

#### Funcionários

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/funcionarios` | Lista todos os funcionários |
| GET | `/funcionarios/cadastrar` | Formulário de cadastro |
| POST | `/funcionarios/salvar` | Salva funcionário |
| GET | `/funcionarios/editar/{id}` | Edita funcionário |
| POST | `/funcionarios/atualizar/{id}` | Atualiza funcionário |
| POST | `/funcionarios/excluir/{id}` | Exclui funcionário |
| GET | `/funcionarios/criar-admin` | Cria administrador inicial do sistema |

#### Produtos

| Método | Rota                        | Descrição                      |
| ------ | --------------------------- | ------------------------------ |
| GET    | `/produtos`                 | Lista todos os produtos        |
| GET    | `/produtos?nome=valor`      | Filtra produtos pelo nome      |
| GET    | `/produtos?categoria=valor` | Filtra produtos pela categoria |
| GET    | `/produtos/cadastrar`       | Exibe o formulário de cadastro |
| POST   | `/produtos/salvar`          | Salva um produto               |
| GET    | `/produtos/editar/{id}`     | Exibe o formulário de edição   |
| POST   | `/produtos/atualizar/{id}`  | Atualiza os dados do produto   |
| GET    | `/produtos/excluir/{id}`    | Remove um produto              |

#### Mesas

| Método | Rota                    | Descrição                      |
| ------ | ----------------------- | ------------------------------ |
| GET    | `/mesas`                | Lista todas as mesas           |
| GET    | `/mesas?numero=valor`   | Filtra mesas pelo número       |
| GET    | `/mesas?status=valor`   | Filtra mesas pelo status       |
| GET    | `/mesas/cadastrar`      | Exibe o formulário de cadastro |
| POST   | `/mesas/salvar`         | Salva uma mesa                 |
| GET    | `/mesas/editar/{id}`    | Exibe o formulário de edição   |
| POST   | `/mesas/atualizar/{id}` | Atualiza os dados da mesa      |
| GET    | `/mesas/excluir/{id}`   | Remove uma mesa                |


#### Pedidos

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/pedidos` | Lista pedidos |
| GET | `/pedidos/cadastrar` | Formulário de cadastro |
| POST | `/pedidos/salvar` | Cria um pedido |
| POST | `/pedidos/status/{id}` | Atualiza o status do pedido |


## Como Executar o Projeto

### 1. Baixar o Projeto

Faça o download do repositório através da opção **Download ZIP** do GitHub ou clone o repositório utilizando Git.

### 2. Configurar o Banco de Dados

O sistema utiliza o PostgreSQL como banco de dados.

Por padrão, a aplicação está configurada com as seguintes credenciais:

```text
Usuário: postgres
Senha: bancodedados
```

Caso deseje utilizar outras credenciais, acesse o arquivo:

```text
src/main/resources/application.properties
```

e altere as propriedades:

```properties
spring.datasource.username=postgres
spring.datasource.password=bancodedados
```

substituindo pelos dados do seu banco PostgreSQL.

### 3. Executar a Aplicação

Entre na pasta raiz do projeto e execute:

```bash
./mvnw spring-boot:run
```

Também é possível executar a aplicação diretamente pela IDE utilizada no desenvolvimento no nosso caso VScode com a extensão: ´Spring Boot Dashboard´.

### 4. Acessar o Sistema

Após a inicialização da aplicação, acesse:

```text
http://localhost:8080
```

Credenciais padrão:

```text
Email: admin@gmail.com
Senha: 123456
```

## Estrutura do Projeto

```text
.
├── main
│   ├── java
│   │   └── edu
│   │       └── ifpr
│   │           └── restaurante
│   │               ├── config
│   │               │   ├── AdminBootstrap.java
│   │               │   ├── LoginInterceptor.java
│   │               │   ├── SecurityConfig.java
│   │               │   └── WebConfig.java
│   │               ├── controllers
│   │               │   ├── cliente
│   │               │   │   ├── ClienteController.java
│   │               │   │   ├── ClienteHomeController.java
│   │               │   │   └── ClientePedidoController.java
│   │               │   ├── funcionario
│   │               │   │   ├── ClientesController.java
│   │               │   │   ├── FuncionarioHomeController.java
│   │               │   │   ├── FuncionariosController.java
│   │               │   │   ├── MesaController.java
│   │               │   │   ├── PedidoController.java
│   │               │   │   └── ProdutoController.java
│   │               │   ├── HomeController.java
│   │               │   └── LoginController.java
│   │               ├── enums
│   │               │   ├── CategoriaProduto.java
│   │               │   ├── StatusMesa.java
│   │               │   └── StatusPedido.java
│   │               ├── exceptions
│   │               │   ├── ClienteNaoEncontradoException.java
│   │               │   ├── EmailJaCadastradoException.java
│   │               │   ├── FuncionarioNaoEncontradoException.java
│   │               │   ├── MesaNaoEncontradaException.java
│   │               │   ├── NumeroJaExisteException.java
│   │               │   ├── NumeroNegativoException.java
│   │               │   ├── NumeroNuloException.java
│   │               │   ├── ProdutoJaExisteException.java
│   │               │   └── ProdutoNaoEncontradoException.java
│   │               ├── models
│   │               │   ├── Cliente.java
│   │               │   ├── Funcionario.java
│   │               │   ├── ItemPedido.java
│   │               │   ├── Mesa.java
│   │               │   ├── Pedido.java
│   │               │   ├── Produto.java
│   │               │   └── Usuario.java
│   │               ├── repositories
│   │               │   ├── ClienteRepository.java
│   │               │   ├── FuncionarioRepository.java
│   │               │   ├── ItemPedidoRepository.java
│   │               │   ├── MesaRepository.java
│   │               │   ├── PedidoRepository.java
│   │               │   └── ProdutoRepository.java
│   │               ├── RestauranteApplication.java
│   │               └── services
│   │                   ├── AutenticacaoService.java
│   │                   ├── ClienteService.java
│   │                   ├── FuncionarioService.java
│   │                   ├── MesaService.java
│   │                   ├── PedidoService.java
│   │                   └── ProdutoService.java
│   └── resources
│       ├── application.properties
│       ├── static
│       │   ├── css
│       │   │   ├── form.css
│       │   │   ├── home.css
│       │   │   ├── layout.css
│       │   │   ├── listar.css
│       │   │   └── login.css
│       │   └── img
│       │       ├── logo-01.png
│       │       ├── logo-02.png
│       │       ├── logo-03.png
│       │       └── logo-04.png
│       └── templates
│           ├── cliente
│           │   ├── cadastrar.html
│           │   ├── cliente-home.html
│           │   ├── editar.html
│           │   ├── pedidos
│           │   │   ├── cadastrar.html
│           │   │   └── listar.html
│           │   └── perfil.html
│           ├── fragments
│           │   ├── footer.html
│           │   ├── header-cliente.html
│           │   ├── header-funcionario.html
│           │   └── header-publico.html
│           ├── funcionario
│           │   ├── clientes
│           │   │   ├── cadastrar.html
│           │   │   ├── editar.html
│           │   │   └── listar.html
│           │   ├── funcionario-home.html
│           │   ├── funcionarios
│           │   │   ├── cadastrar.html
│           │   │   ├── editar.html
│           │   │   └── listar.html
│           │   ├── mesas
│           │   │   ├── cadastrar.html
│           │   │   ├── editar.html
│           │   │   └── listar.html
│           │   ├── pedidos
│           │   │   ├── cadastrar.html
│           │   │   └── listar.html
│           │   └── produtos
│           │       ├── cadastrar.html
│           │       ├── editar.html
│           │       └── listar.html
│           ├── home.html
│           └── login.html
└── test
    ├── java
    │   └── edu
    │       └── ifpr
    │           └── restaurante
    │               ├── RestauranteApplicationTests.java
    │               └── services
    │                   └── ClienteServiceTest.java
    └── resources
        └── mockito-extensions
            └── org.mockito.plugins.MockMaker

```

## Autores

* Gabriel dos Santos Cardozo
* Vinicius Rambo Padilha
