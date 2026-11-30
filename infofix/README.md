# InfoFix — Sistema de Assistência Técnica

Projeto acadêmico da disciplina Desenvolvimento de Sistemas Corporativos — UERN. Empresa fictícia, sistema web simplificado para organizar clientes, equipamentos e ordens de serviço.

## Tecnologias

Java 17, Spring Boot 3.5.8, Maven, Tomcat embutido, Spring MVC, Spring Data JPA, Spring Security, MySQL, HTML5, CSS3 e JavaScript. Eclipse com suporte a Maven (m2e). H2 apenas para testes automatizados.

## 1. Pré-requisitos

- Instalar JDK 17 ou 21 (configurar JAVA_HOME e PATH, se usar terminal).
- Instalar Eclipse IDE for Enterprise Java and Web Developers, com Java 17 configurado.
- Instalar MySQL Server 8 e, opcionalmente, MySQL Workbench.
- Maven 3.6.3 ou superior para execução no terminal. Eclipse inclui integração Maven.
- Internet para baixar as dependências Maven na primeira execução.

## 2. Criar o banco

No MySQL Workbench, conecte como administrador e execute o arquivo `database/criar_banco.sql`. Antes de executar, substitua a senha de exemplo pela sua. O script cria o banco `infofix`, o usuário local `infofix_app` e os privilégios necessários. Não inclua a senha real em nenhum arquivo versionado. Se o usuário já existir, use sua senha vigente ou altere-a no MySQL. Alternativamente, utilize uma conta existente com acesso ao banco e ajuste DB_USER.

## 3. Configurar e rodar no Eclipse

1. Extraia o ZIP. No Eclipse, selecione **File > Import > Maven > Existing Maven Projects**.
2. Escolha a pasta `infofix` (onde está o `pom.xml`). Clique em Finish.
3. Aguarde a resolução das dependências. Se necessário, clique com o botão direito no projeto > Maven > Update Project.
4. Abra `src/main/java/br/com/infofix/InfoFixApplication.java`.
5. Abra **Run > Run Configurations > Java Application**, crie uma configuração, selecione o projeto e a classe principal `br.com.infofix.InfoFixApplication`.
6. Na aba **Environment**, adicione as variáveis abaixo (New). Use senhas próprias, com pelo menos 12 caracteres e até 72 bytes para os usuários do sistema.

| Variável | Valor sugerido / explicação |
|---|---|
| DB_USER | infofix_app |
| DB_PASSWORD | senha real do usuário MySQL |
| ADMIN_PASSWORD | senha inicial do administrador |
| EMPLOYEE_PASSWORD | senha inicial do funcionário |
| DB_URL | opcional; padrão jdbc:mysql://127.0.0.1:3306/infofix?serverTimezone=UTC |
| PORT | opcional; padrão 8080 |

7. Clique em Apply e Run. O Tomcat embutido inicia junto com Spring Boot; não é necessário instalar outro Tomcat.
8. Abra `http://localhost:8080` no navegador. O Hibernate cria as tabelas na primeira execução.
9. Entre como `admin` ou `funcionario` com as respectivas senhas definidas nas variáveis.

**Importante:** as senhas iniciais são aplicadas apenas quando a conta ainda não existe no banco. Alterar a variável depois não redefine a senha. Não compartilhe as credenciais pessoais no GitHub. Para avaliação, o professor pode configurar suas próprias senhas em um banco novo.

### Alternativa: terminal PowerShell (Windows)

Abra o terminal na pasta do `pom.xml` e configure as variáveis na sessão atual. Use seus próprios valores; exemplos são apenas marcadores:

```powershell
$env:DB_USER = 'infofix_app'
$env:DB_PASSWORD = 'SUBSTITUA_PELA_SENHA_MYSQL'
$env:ADMIN_PASSWORD = 'SUBSTITUA_PELA_SENHA_ADMIN'
$env:EMPLOYEE_PASSWORD = 'SUBSTITUA_PELA_SENHA_FUNCIONARIO'
mvn spring-boot:run
```

Para gerar e executar o JAR (com as mesmas variáveis):

```powershell
mvn clean package
java -jar target/infofix-1.0.0.jar
```

## 4. Roteiro de demonstração

1. Entre como administrador.
2. Cadastre um cliente fictício, por exemplo Ana Souza, ana@example.com e um telefone de teste.
3. Cadastre seu equipamento: notebook, modelo fictício N15, série TESTE001.
4. Abra uma OS com defeito `Não liga`.
5. Atualize a OS para Em andamento, com diagnóstico `Fonte com defeito` e valor 150,00.
6. Atualize para Concluída. O sistema exige diagnóstico para concluir e não permite reabrir uma ordem encerrada.
7. Abra outra OS para testar pesquisa e cancelamento. Apenas administrador pode cancelar.
8. Acesse Relatórios: confira quantidades e valor das ordens concluídas. Filtre por datas de abertura e imprima se desejar.
9. Saia e entre como funcionário. Verifique que relatórios e cancelamento não estão disponíveis.
10. Reinicie o sistema e confirme que os registros continuam no MySQL.

## 5. Arquitetura MVC

- Visão/aplicação: `src/main/resources/static/` (HTML, CSS, JavaScript).
- Controle/negócios: `controller/` (API REST), `service/` (regras de negócio), `dto/` (entrada, validação e saída).
- Modelo/persistência: `model/` (entidades), `repository/` (JPA), MySQL.
- Segurança: `config/` (Spring Security, BCrypt, CSRF e inicialização de contas).

## 6. API REST

Autenticação por sessão; operações de alteração exigem token CSRF, obtido via GET `/api/csrf`. O front-end já realiza esse fluxo.

| Método | Rota | Permissão |
|---|---|---|
| GET | /api/sessao | ambos |
| GET, POST | /api/clientes | ambos |
| PUT | /api/clientes/{id} | ambos |
| GET, POST | /api/equipamentos | ambos |
| PUT | /api/equipamentos/{id} | ambos |
| GET, POST | /api/ordens | ambos |
| PUT | /api/ordens/{id} | ambos |
| PATCH | /api/ordens/{id}/cancelar | administrador |
| GET | /api/relatorios | administrador |

Consultas aceitam `q`; ordens também aceitam `status`, `inicio`, `fim` (AAAA-MM-DD). Relatórios aceitam `inicio` e `fim`, referentes à data de abertura. Os valores de serviços concluídos não comprovam recebimento financeiro.

## 7. Testes

Execute `mvn test` ou, no Eclipse, Run As > Maven test. Os testes usam H2 em memória com credenciais fictícias e não exigem o MySQL. Verificam autenticação, autorização, CSRF, cadastro e transições de OS. Ainda é necessário validar manualmente o MySQL e o navegador. A compilação e execução dos testes não foram realizadas no ambiente de geração do ZIP (Maven indisponível).

## 8. Entrega via GitHub

Crie um repositório vazio chamado `infofix` no GitHub. A partir da pasta do projeto:

```bash
git init
git add .
git commit -m "Projeto academico InfoFix"
git branch -M main
git remote add origin https://github.com/SEU_USUARIO/infofix.git
git push -u origin main
```

Substitua SEU_USUARIO pela sua conta. Confira se o professor consegue acessar o repositório. Envie o link no AVA se o envio estiver habilitado. A documentação do estudo de caso está em `docs/ESTUDO_DE_CASO.md` e a lista de conferência em `docs/CHECKLIST.md`.

## Limites do escopo

Sistema acadêmico local, sem controle de pagamentos, estoque de peças, exclusão de histórico ou recuperação de senhas. O proprietário de equipamento não pode ser trocado após o cadastro. Ordens concluídas/canceladas ficam encerradas. Os relatórios consideram data de abertura. Para implantação pública, são necessários HTTPS, revisão de segurança, atualização de dependências, migrações, backups e controles operacionais adicionais. Não exponha o ambiente de demonstração diretamente à internet.
