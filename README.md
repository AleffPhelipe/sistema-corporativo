# InfoFix — Sistema de Assistência Técnica

Projeto acadêmico desenvolvido para a disciplina de Desenvolvimento de Sistemas Corporativos da Universidade do Estado do Rio Grande do Norte (UERN).

## 1. Sobre o projeto

O InfoFix é um sistema corporativo web para uma empresa fictícia de assistência técnica de computadores e equipamentos eletrônicos. O objetivo é centralizar o cadastro de clientes e equipamentos, organizar as ordens de serviço e acompanhar os reparos realizados pela empresa.

O sistema permite registrar defeitos, diagnósticos, valores e situações dos serviços, além de consultar registros e gerar relatórios administrativos.

## 2. Funcionalidades

- Autenticação e autorização por perfil de usuário;
- Cadastro, edição e consulta de clientes;
- Cadastro, edição e consulta de equipamentos vinculados aos clientes;
- Abertura e acompanhamento de ordens de serviço;
- Registro de diagnóstico e valor do serviço;
- Controle de situação: aberta, em andamento, concluída e cancelada;
- Pesquisa e filtros de registros;
- Relatórios de ordens de serviço e valores de serviços concluídos;
- Persistência dos dados no MySQL.

### Perfis de acesso

| Funcionalidade | Administrador | Funcionário |
| --- | :---: | :---: |
| Cadastrar, editar e consultar clientes | Sim | Sim |
| Cadastrar, editar e consultar equipamentos | Sim | Sim |
| Abrir e acompanhar ordens de serviço | Sim | Sim |
| Registrar diagnóstico e concluir serviços | Sim | Sim |
| Cancelar ordens de serviço | Sim | Não |
| Acessar relatórios administrativos | Sim | Não |

## 3. Tecnologias utilizadas

| Tecnologia | Finalidade |
| --- | --- |
| Java 17 | Linguagem e versão-alvo de compilação |
| Spring Boot 3.5.8 | Desenvolvimento do back-end |
| Spring MVC | API REST e controle das requisições |
| Spring Security | Autenticação, autorização e proteção CSRF |
| Spring Data JPA e Hibernate | Persistência de dados |
| Apache Maven | Dependências, compilação e testes |
| Apache Tomcat | Servidor web embutido |
| MySQL | Banco de dados relacional |
| HTML5, CSS3 e JavaScript | Interface web |
| JUnit, MockMvc e H2 | Testes automatizados |
| Git e GitHub | Controle de versão e publicação |

Ambiente utilizado para validação: IntelliJ IDEA Community Edition, Windows, JDK 25.0.1 (compilação com alvo Java 17) e MySQL Server 26.10. O projeto também pode ser importado no Eclipse com suporte a Maven.

## 4. Arquitetura do sistema

O projeto segue a arquitetura MVC (Model-View-Controller), organizada em três camadas:

- **Aplicação (View):** páginas HTML, CSS e JavaScript, responsáveis pela interface e interação com o usuário.
- **Negócios (Controller e Service):** API REST, validação de entradas, regras de negócio e controle das operações.
- **Persistência (Model e Repository):** entidades JPA, repositórios e comunicação com o MySQL.

```mermaid
flowchart TD
    A[Interface web] --> B[Controllers - API REST]
    B --> C[Services - Regras de negócio]
    C --> D[Repositories - JPA]
    D --> E[(MySQL)]
```

### Estrutura do projeto

```text
sistema-corporativo/
├── README.md
├── .gitignore
└── infofix/
    ├── database/
    │   └── criar_banco.sql
    ├── docs/
    │   ├── ESTUDO_DE_CASO.md
    │   └── CHECKLIST.md
    ├── src/
    │   ├── main/
    │   │   ├── java/br/com/infofix/
    │   │   │   ├── config/
    │   │   │   ├── controller/
    │   │   │   ├── dto/
    │   │   │   ├── model/
    │   │   │   ├── repository/
    │   │   │   ├── service/
    │   │   │   └── InfoFixApplication.java
    │   │   └── resources/
    │   │       ├── static/
    │   │       └── application.properties
    │   └── test/
    ├── .gitignore
    ├── pom.xml
    └── README.md
```

## 5. Modelagem e regras de negócio

As principais entidades são `Cliente`, `Equipamento`, `OrdemServico` e `Usuario`.

- Um cliente pode possuir vários equipamentos.
- Um equipamento pode possuir várias ordens de serviço.
- Uma ordem é vinculada a um equipamento e registra o usuário responsável pela abertura.
- O proprietário de um equipamento não pode ser alterado após seu cadastro.
- A ordem é aberta inicialmente e pode passar para em andamento e, posteriormente, concluída.
- A conclusão exige diagnóstico; ordens encerradas não podem ser reabertas.
- Somente o administrador pode cancelar ordens ainda não encerradas.

```mermaid
stateDiagram-v2
    [*] --> Aberta
    Aberta --> Em_andamento
    Em_andamento --> Concluida
    Aberta --> Cancelada: Administrador
    Em_andamento --> Cancelada: Administrador
    Concluida --> [*]
    Cancelada --> [*]
```

## 6. Como instalar e executar

### 6.1. Pré-requisitos

- JDK 17 ou 21 (Java 25 também foi utilizado com sucesso na validação).
- Maven 3.6.3 ou superior, ou integração Maven da IDE.
- MySQL Server compatível com o projeto e em execução.
- IntelliJ IDEA Community Edition ou Eclipse com suporte Maven.
- MySQL Workbench (opcional, para administração do banco).
- Acesso à internet para baixar as dependências Maven na primeira execução.

O Tomcat é integrado ao Spring Boot. Não é necessário instalar um servidor Tomcat separado.

### 6.2. Obter o código-fonte

Clone o repositório ou faça o download pelo GitHub, em **Code > Download ZIP**.

```bash
git clone https://github.com/AleffPhelipe/sistema-corporativo.git
cd sistema-corporativo/infofix
```

A pasta `infofix`, que contém o `pom.xml`, é a raiz do projeto Maven. Os comandos Maven apresentados neste documento devem ser executados nessa pasta.

### 6.3. Configurar o MySQL

Conecte-se ao MySQL com uma conta administrativa. Execute:

```sql
CREATE DATABASE IF NOT EXISTS infofix
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

Recomenda-se utilizar o usuário de aplicação `infofix_app` com privilégios restritos ao banco `infofix`. O [script SQL](./infofix/database/criar_banco.sql) contém a criação do banco, usuário e permissões. Substitua a senha de exemplo apenas em uma cópia local ou no editor SQL antes de executá-lo. Se a conta já existir, utilize a senha vigente ou altere-a administrativamente.

O ambiente acadêmico foi validado usando uma instância local na porta **3307** e o usuário `root`. Para uma instalação comum na porta **3306**, basta ajustar a variável `DB_URL`. Não é obrigatório criar uma segunda instância do MySQL.

O Hibernate cria as tabelas automaticamente na inicialização (`ddl-auto=update`).

### 6.4. Variáveis de ambiente

Configure as seguintes variáveis antes de executar a aplicação:

| Variável | Valor ou finalidade |
| --- | --- |
| `DB_URL` | `jdbc:mysql://127.0.0.1:3307/infofix?serverTimezone=UTC` (troque para 3306 se necessário) |
| `DB_USER` | `infofix_app` (recomendado) ou uma conta existente com acesso ao banco |
| `DB_PASSWORD` | Senha do usuário MySQL escolhido |
| `ADMIN_PASSWORD` | Senha inicial do administrador |
| `EMPLOYEE_PASSWORD` | Senha inicial do funcionário |
| `PORT` | Opcional; padrão 8080 |
| `COOKIE_SECURE` | Opcional; false no ambiente HTTP local |

As senhas iniciais de administrador e funcionário devem possuir pelo menos 12 caracteres e no máximo 72 bytes em UTF-8. Escolha senhas próprias. Não coloque credenciais reais no código ou no GitHub.

As senhas iniciais são utilizadas somente na criação das contas. Alterar essas variáveis depois que as contas existem não redefine suas senhas no banco.

### 6.5. Executar no IntelliJ IDEA Community Edition

1. Abra a pasta `infofix` ou seu `pom.xml` pelo menu **File > Open**.
2. Confirme a importação Maven e sincronize as dependências.
3. Acesse **Run > Edit Configurations** e adicione uma configuração do tipo **Application**.
4. Configure os campos abaixo.

| Campo | Valor |
| --- | --- |
| Name | InfoFix |
| Main class | `br.com.infofix.InfoFixApplication` |
| Classpath | Módulo Maven InfoFix |
| JDK | JDK 17 ou 21 (ou o JDK validado) |
| Working directory | Pasta `infofix` que contém o `pom.xml` |
| Environment variables | Variáveis da seção 6.4 |

5. Deixe **Store as project file** desmarcado para não compartilhar a configuração com credenciais.
6. Clique em **Apply**, **OK** e **Run**.

### 6.6. Executar no Eclipse

1. Acesse **File > Import > Maven > Existing Maven Projects**.
2. Selecione a pasta `infofix` e conclua a importação.
3. Acesse **Run > Run Configurations > Java Application**.
4. Selecione o projeto e a classe `br.com.infofix.InfoFixApplication`.
5. Na aba **Environment**, configure as variáveis da seção 6.4.
6. Clique em **Apply** e **Run**.

### 6.7. Executar pelo terminal do Windows (PowerShell)

Na pasta que contém o `pom.xml`, configure as variáveis. Substitua os marcadores pelas suas próprias senhas antes de executar.

```powershell
$env:DB_URL = 'jdbc:mysql://127.0.0.1:3307/infofix?serverTimezone=UTC'
$env:DB_USER = 'infofix_app'
$env:DB_PASSWORD = 'SUA_SENHA_MYSQL'
$env:ADMIN_PASSWORD = 'SUA_SENHA_ADMINISTRADOR'
$env:EMPLOYEE_PASSWORD = 'SUA_SENHA_FUNCIONARIO'
mvn spring-boot:run
```

Se o MySQL estiver na porta 3306, ajuste o endereço acima. Se utilizar outra conta MySQL, ajuste também `DB_USER` e `DB_PASSWORD`.

### 6.8. Acessar o sistema

Com a aplicação em execução, abra [http://localhost:8080](http://localhost:8080).

| Perfil | Usuário | Senha |
| --- | --- | --- |
| Administrador | `admin` | Senha definida em `ADMIN_PASSWORD` na criação da conta |
| Funcionário | `funcionario` | Senha definida em `EMPLOYEE_PASSWORD` na criação da conta |

## 7. API REST

A API utiliza autenticação por sessão. O front-end obtém o token CSRF em `GET /api/csrf` e o envia nas operações de alteração.

| Método | Endpoint | Acesso |
| --- | --- | --- |
| GET | `/api/sessao` | Ambos os perfis |
| GET, POST | `/api/clientes` | Ambos os perfis |
| PUT | `/api/clientes/{id}` | Ambos os perfis |
| GET, POST | `/api/equipamentos` | Ambos os perfis |
| PUT | `/api/equipamentos/{id}` | Ambos os perfis |
| GET, POST | `/api/ordens` | Ambos os perfis |
| PUT | `/api/ordens/{id}` | Ambos os perfis |
| PATCH | `/api/ordens/{id}/cancelar` | Administrador |
| GET | `/api/relatorios` | Administrador |

As consultas aceitam o parâmetro `q`. Ordens também aceitam `status`, `inicio` e `fim`; relatórios aceitam `inicio` e `fim`. As datas seguem o formato `AAAA-MM-DD` e os filtros de período se referem à abertura da ordem.

## 8. Roteiro de demonstração

1. Entre como administrador.
2. Cadastre um cliente fictício, por exemplo Ana Souza (`ana@example.com`).
3. Cadastre um notebook vinculado ao cliente, com modelo N15.
4. Abra uma ordem de serviço com o defeito “Não liga”.
5. Atualize a situação para Em andamento, informe um diagnóstico e o valor de R$ 150,00.
6. Conclua a ordem de serviço e verifique a atualização da visão geral.
7. Abra outra ordem para testar o cancelamento e a consulta de registros.
8. Acesse Relatórios e verifique os valores e quantidades.
9. Saia da conta administrativa e entre como funcionário. Verifique as restrições de acesso.
10. Reinicie a aplicação e confirme a persistência dos registros no MySQL.

## 9. Testes automatizados

Para executar os testes, utilize o comando abaixo na pasta `infofix`:

```bash
mvn test
```

No IntelliJ, utilize **Maven > InfoFix > Lifecycle > test**. No Eclipse, utilize **Run As > Maven test**.

Os testes usam JUnit, Spring Boot Test, MockMvc e um banco H2 em memória, separado do MySQL utilizado pela aplicação. O arquivo de testes é `src/test/java/br/com/infofix/SistemaTest.java`.

| Teste | Objetivo |
| --- | --- |
| `acessoAnonimo` | Bloquear acesso não autenticado à API |
| `loginReal` | Validar login administrativo e senha armazenada em hash |
| `permissoes` | Verificar as restrições do perfil funcionário |
| `csrfObrigatorio` | Bloquear alteração sem token CSRF |
| `fluxoOrdem` | Testar cadastros, transições de ordens, cancelamento e relatório |

### Resultado obtido em 30/11/2026

```text
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Os cinco testes passaram. Também foram confirmados a inicialização do Spring Boot, a conexão com o MySQL, o acesso à interface web, o login administrativo e a geração do JAR. Os testes automatizados não substituem a conferência manual de todas as funcionalidades no navegador.

## 10. Compilação e arquivo executável

Na pasta `infofix`, execute:

```bash
mvn clean package
```

O Maven compila o projeto, executa os testes e gera o arquivo `target/infofix-1.0.0.jar`.

Para iniciar pelo JAR, configure as mesmas variáveis de ambiente da seção 6.4 e execute:

```bash
java -jar target/infofix-1.0.0.jar
```

O empacotamento com `mvn package` foi concluído com `BUILD SUCCESS` em 30/11/2026. A execução diretamente pelo JAR ainda deve ser conferida separadamente.

## 11. Segurança e limitações

- Senhas dos usuários armazenadas como hashes BCrypt.
- Autenticação por sessão e autorização por perfil.
- Proteção CSRF, cookies HttpOnly e validação de entradas.
- Credenciais configuradas por variáveis de ambiente.
- Arquivos locais da IDE e artefatos compilados excluídos do versionamento.

Este projeto possui finalidade acadêmica e foi desenvolvido para execução local. Não inclui controle de pagamentos, estoque de peças ou recuperação de senha. Os valores dos serviços concluídos não comprovam recebimento financeiro. Para uso em produção, são necessários HTTPS, revisão de segurança, atualização de dependências, backups e outras medidas operacionais.

## 12. Documentação do estudo de caso

- [Código-fonte do projeto](./infofix/src/)
- [Estudo de caso](./infofix/docs/ESTUDO_DE_CASO.md)
- [Checklist de entrega](./infofix/docs/CHECKLIST.md)
- [Script do banco de dados](./infofix/database/criar_banco.sql)
- [Configuração Maven](./infofix/pom.xml)

## 13. Informações acadêmicas

- **Instituição:** Universidade do Estado do Rio Grande do Norte (UERN).
- **Curso:** Sistemas para Internet — modalidade a distância.
- **Disciplina:** Desenvolvimento de Sistemas Corporativos.
- **Atividade:** Unidade 3 — Estudo de Caso: Desenvolvimento de um Sistema Corporativo.
- **Projeto:** InfoFix — Sistema de Assistência Técnica.
- **Ano:** 2026.

O código-fonte e a documentação estão disponíveis neste repositório para avaliação acadêmica.
