============================================================
              INFOFIX - SISTEMA DE ASSISTENCIA TECNICA
============================================================

Instituicao: Universidade do Estado do Rio Grande do Norte
Curso: Sistemas para Internet - EaD
Disciplina: Desenvolvimento de Sistemas Corporativos
Atividade: Unidade 3 - Estudo de Caso
Ano: 2026

============================================================
1. APRESENTACAO DO PROJETO
============================================================

O InfoFix e um sistema corporativo web desenvolvido para uma
empresa ficticia de assistencia tecnica de computadores e
equipamentos eletronicos.

O sistema permite organizar clientes, equipamentos e ordens
de servico, facilitando o acompanhamento das manutencoes
realizadas pela empresa.

============================================================
2. FUNCIONALIDADES
============================================================

- Autenticacao de usuarios;
- Autorizacao por perfil de acesso;
- Cadastro e edicao de clientes;
- Cadastro e consulta de equipamentos;
- Abertura de ordens de servico;
- Registro de defeitos e diagnosticos;
- Registro de valores dos servicos;
- Acompanhamento das manutencoes;
- Conclusao e cancelamento de ordens;
- Consultas e relatorios administrativos;
- Persistencia de dados no MySQL.

============================================================
3. TECNOLOGIAS UTILIZADAS
============================================================

- Java 17;
- Spring Boot 3.5.8;
- Spring MVC;
- Spring Security;
- Spring Data JPA;
- Hibernate;
- Apache Maven;
- Apache Tomcat;
- MySQL;
- HTML5;
- CSS3;
- JavaScript;
- JUnit;
- H2 Database;
- Git e GitHub;
- IntelliJ IDEA Community Edition.

============================================================
4. ARQUITETURA DO SISTEMA
============================================================

O sistema utiliza a arquitetura MVC
(Model-View-Controller), organizada em tres camadas:

APLICACAO:
Interface desenvolvida em HTML, CSS e JavaScript.

NEGOCIOS:
Controllers e Services responsaveis pelas requisicoes,
validacoes e regras de negocio.

PERSISTENCIA:
Entidades, repositorios JPA e banco de dados MySQL.

============================================================
5. REQUISITOS PARA EXECUCAO
============================================================

- Java JDK 17 ou superior compativel;
- Apache Maven;
- MySQL Server;
- IntelliJ IDEA ou Eclipse;
- Navegador web.

O servidor Apache Tomcat esta integrado ao Spring Boot,
nao sendo necessaria sua instalacao separadamente.

============================================================
6. CONFIGURACAO DO BANCO DE DADOS
============================================================

Abra o MySQL Workbench e conecte-se ao servidor MySQL.

Execute o comando:

CREATE DATABASE IF NOT EXISTS infofix
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

Configuracoes utilizadas no ambiente de desenvolvimento:

Host: 127.0.0.1
Porta: 3307
Banco de dados: infofix
Usuario: root
Senha: definida durante a instalacao do MySQL.

Recomenda-se utilizar um usuario exclusivo para a aplicacao,
com permissoes restritas ao banco infofix.

Caso o MySQL utilize a porta padrao 3306, ajuste a variavel
DB_URL de acordo com o ambiente.

As tabelas sao criadas automaticamente pelo Hibernate.

============================================================
7. CONFIGURACAO DO PROJETO
============================================================

Abra a pasta infofix no IntelliJ IDEA ou importe o projeto
Maven pelo Eclipse.

Classe principal:

br.com.infofix.InfoFixApplication

Configure as seguintes variaveis de ambiente:

DB_URL=jdbc:mysql://127.0.0.1:3307/infofix?serverTimezone=UTC
DB_USER=root
DB_PASSWORD=SUA_SENHA_MYSQL
ADMIN_PASSWORD=SUA_SENHA_ADMINISTRADOR
EMPLOYEE_PASSWORD=SUA_SENHA_FUNCIONARIO

Substitua os valores de exemplo pelas senhas escolhidas.

As senhas iniciais dos usuarios do sistema devem possuir
pelo menos 12 caracteres e no maximo 72 bytes em UTF-8.

Nao publique senhas pessoais no GitHub.

============================================================
8. EXECUCAO DO SISTEMA
============================================================

Execute a classe InfoFixApplication pela IDE.

Tambem e possivel executar pelo terminal, dentro da pasta
infofix, utilizando o comando:

mvn spring-boot:run

As variaveis de ambiente devem estar configuradas antes
da execucao.

Apos a inicializacao, acesse:

http://localhost:8080

============================================================
9. USUARIOS DO SISTEMA
============================================================

ADMINISTRADOR

Usuario: admin
Senha: definida na variavel ADMIN_PASSWORD durante a
criacao inicial da conta.

Permissoes:
- Gerenciar clientes;
- Gerenciar equipamentos;
- Gerenciar ordens de servico;
- Cancelar ordens de servico;
- Acessar relatorios administrativos.

FUNCIONARIO

Usuario: funcionario
Senha: definida na variavel EMPLOYEE_PASSWORD durante a
criacao inicial da conta.

Permissoes:
- Cadastrar e consultar clientes;
- Cadastrar e consultar equipamentos;
- Abrir ordens de servico;
- Registrar diagnosticos;
- Atualizar e concluir servicos.

O funcionario nao possui permissao para cancelar ordens
ou acessar relatorios administrativos.

============================================================
10. TESTES AUTOMATIZADOS
============================================================

Para executar os testes automatizados, utilize:

mvn test

Os testes utilizam JUnit, Spring Boot Test, MockMvc e um
banco de dados H2 em memoria, independente do MySQL.

RESULTADOS OBTIDOS EM 30/11/2026:

Testes executados: 5
Testes aprovados: 5
Falhas: 0
Erros: 0
Testes ignorados: 0
Taxa de aprovacao: 100%

Resultado: BUILD SUCCESS

Tambem foram confirmados a inicializacao do sistema,
a conexao com o MySQL e o login administrativo.

============================================================
11. COMPILACAO E GERACAO DO JAR
============================================================

Para compilar e empacotar o projeto, execute:

mvn clean package

O arquivo executavel sera gerado em:

target/infofix-1.0.0.jar

Para executar o arquivo JAR, configure previamente as
variaveis de ambiente e utilize:

java -jar target/infofix-1.0.0.jar

O empacotamento foi realizado com sucesso em 30/11/2026.

Resultado: BUILD SUCCESS

A execucao diretamente pelo JAR deve ser verificada
separadamente.

============================================================
12. SEGURANCA
============================================================

O sistema possui os seguintes mecanismos de seguranca:

- Autenticacao de usuarios;
- Autorizacao por perfil;
- Senhas armazenadas com hash BCrypt;
- Protecao CSRF;
- Validacao de dados;
- Controle de sessoes;
- Credenciais por variaveis de ambiente;
- Exclusao de arquivos locais pelo .gitignore.

O sistema foi desenvolvido para fins academicos e
execucao local.

============================================================
13. DOCUMENTACAO COMPLEMENTAR
============================================================

A documentacao completa esta disponivel nos arquivos:

infofix/README.md
infofix/docs/ESTUDO_DE_CASO.md
infofix/docs/CHECKLIST.md
infofix/database/criar_banco.sql

============================================================
14. REPOSITORIO GITHUB
============================================================

https://github.com/AleffPhelipe/sistema-corporativo

Codigo-fonte:

https://github.com/AleffPhelipe/sistema-corporativo/tree/main/infofix

============================================================
                     FIM DA DOCUMENTACAO
============================================================