# consigando_lab

Back-end de um sistema de análise de crédito. A ideia: a pessoa envia os documentos de quem pede o crédito, uma IA lê esses documentos e o banco recebe um painel para decidir se empresta.

**Hoje o projeto é só a casca:** a aplicação sobe, conversa com o banco e responde em um endereço de status. As regras de crédito, a IA e o painel ainda não existem.

## O que você precisa instalar

- [Git](https://git-scm.com/downloads)
- [Docker Desktop](https://www.docker.com/products/docker-desktop/), aberto e rodando

Não é preciso instalar Java, Maven nem PostgreSQL: tudo roda em containers.

## Rodando pela primeira vez

1. Baixe o projeto do GitHub:

   ```
   git clone https://github.com/ivanolivendev/consigando_lab.git
   cd consigando_lab
   ```

   Se o repositório for privado, o dono precisa antes adicionar você em *Settings > Collaborators*.

2. Suba tudo:

   ```
   docker compose up --build
   ```

   A primeira vez demora mais, porque baixa o Java, o PostgreSQL e as dependências. Está pronto quando aparecer `Started ConsigandoLabApplication`.

3. Abra <http://localhost:8080/api/v1/status> no navegador. A resposta deve ser parecida com esta:

   ```json
   {"mensagem": "Tudo no ar! Esta mensagem veio do PostgreSQL.", "versaoDoJava": "21.0.13.1+2-LTS"}
   ```

Para parar, use `Ctrl+C`.

## Comandos do dia a dia

| Para | Comando |
| --- | --- |
| Subir, aplicando o que mudou no código | `docker compose up --build` |
| Rodar os testes | `docker compose run --rm --build testes` |
| Desligar tudo | `docker compose --profile testes down` |
| Desligar e **apagar os dados do banco** | `docker compose --profile testes down -v` |

Para abrir o banco em um programa como o DBeaver: `localhost`, porta `5433`, com banco, usuário e senha `consigando`.

## Se algo der errado

- **`Cannot connect to the Docker daemon`** ou erro com `dockerDesktopLinuxEngine`: o Docker Desktop não está aberto.
- **`port is already allocated`**: outro programa usa a porta. Crie um arquivo `.env` na raiz com `APP_PORT=8081` ou `DB_PORT=5434` e suba de novo.

## Como o código está organizado

A arquitetura é hexagonal: a regra de negócio fica no centro, em Java puro, e fala com o mundo por interfaces chamadas *portas*. Quem implementa ou chama essas portas são os *adaptadores*.

```
bootstrap/              liga os módulos e inicia a aplicação
modulos/
  status/               módulo de demonstração
    dominio/            o que o negócio é
    aplicacao/          o que o sistema faz, e suas portas de entrada e saída
    adaptadores/        REST, banco de dados e configuração do Spring
```

O caminho de uma chamada ao status, bom para ler o código pela primeira vez:

1. `StatusController` recebe a requisição HTTP (adaptador de entrada).
2. `ConsultarStatus` é a porta de entrada, implementada por `StatusService`.
3. `RepositorioDeMensagens` é a porta de saída.
4. `RepositorioDeMensagensPostgres` busca a mensagem no banco (adaptador de saída).

### Acoplando um módulo novo

1. Crie `modulos/<nome>/` com `dominio`, `aplicacao` e `adaptadores`, usando `status` como modelo e o pacote `lab.consigando.<nome>`.
2. No `pom.xml` da raiz, inclua os três em `<modules>` e em `<dependencyManagement>`.
3. No `bootstrap/pom.xml`, adicione a dependência `<nome>-adaptadores`. O Spring encontra o resto sozinho.
4. Coloque as tabelas em `adaptadores/src/main/resources/db/migration/<nome>/`, em um esquema próprio do módulo. O nome do arquivo começa com data e sequência, como `V202612280001__criar_mensagem.sql`. Depois de aplicado, o arquivo não muda mais: crie outro.

Um módulo não acessa o código interno do outro. Quando precisar, ele usa só o pacote `contrato` do outro módulo. `ArquiteturaTest` verifica essas regras.

## Tecnologias

Java 21, Spring Boot 4.2 (web, validação, JPA e Actuator), PostgreSQL 17, Flyway, Maven, JUnit e ArchUnit.

A API ainda não tem login, por isso as portas só aceitam conexões da própria máquina. As senhas do `docker-compose.yml` servem só para desenvolvimento.
