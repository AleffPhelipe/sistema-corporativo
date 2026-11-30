# UERN — Desenvolvimento de Sistemas Corporativos

**Estudo de caso: InfoFix — Sistema de Assistência Técnica**

Acadêmico: preencher com seu nome. Professor: Francisco Chagas de Lima Júnior. Unidade 3.

## 1. Definição do cenário da empresa fictícia

A InfoFix é uma empresa fictícia que presta serviços de manutenção em computadores, notebooks e outros equipamentos eletrônicos. Atualmente, o registro de clientes e dos reparos é feito manualmente. Isso dificulta encontrar informações, acompanhar o andamento dos serviços e identificar quais atendimentos estão pendentes.

A proposta é implementar um sistema web corporativo simples para registrar clientes, seus equipamentos e as ordens de serviço, permitindo que funcionários acompanhem o reparo e que o administrador consulte relatórios de atendimento. O sistema utiliza Java e a arquitetura MVC, separando a aplicação, as regras de negócio e a persistência.

## 2. Apresentação da proposta de desenvolvimento

A camada de aplicação utiliza HTML5, CSS3 e JavaScript para disponibilizar telas de login, cadastros, acompanhamento de ordens e relatórios. As páginas fazem requisições HTTP à API REST do Spring Boot.

A camada de negócios utiliza controllers e services em Java. Recebe os dados, valida as operações, controla as permissões e aplica as regras de transição de status das ordens de serviço.

A camada de persistência utiliza entidades JPA e repositórios Spring Data JPA para armazenar os registros no MySQL. O projeto utiliza Maven para dependências, Eclipse como IDE prevista e Tomcat embutido como servidor web.

```mermaid
flowchart TD
    A[Visão: HTML, CSS e JavaScript] -->|HTTP e JSON| B[Controle: Controller e Service]
    B --> C[Modelo: Entity e Repository]
    C --> D[(MySQL)]
```

## 3. Definição das transações e modelagem

### Requisitos funcionais

- RF01: autenticar usuários por login e senha.
- RF02: controlar permissões de administrador e funcionário.
- RF03: cadastrar, editar e consultar clientes.
- RF04: cadastrar, editar e consultar equipamentos vinculados aos clientes.
- RF05: abrir uma ordem de serviço registrando o equipamento e o defeito.
- RF06: atualizar diagnóstico, valor e status da ordem.
- RF07: cancelar ordens não encerradas (administrador).
- RF08: consultar ordens por cliente, equipamento, defeito, número, status e data de abertura.
- RF09: gerar relatórios de atendimento e valores das ordens concluídas (administrador).
- RF10: manter os dados persistidos no banco relacional.

### Regras de negócio

1. O equipamento pertence a um cliente já cadastrado; seu proprietário não é alterado depois do cadastro.
2. Uma nova ordem começa aberta, com valor zero.
3. A ordem pode passar de aberta para em andamento e depois concluída. Em um status não encerrado, diagnóstico e valor podem ser atualizados sem mudar o status.
4. A conclusão exige diagnóstico e valor não negativo.
5. Apenas administrador cancela uma ordem aberta ou em andamento.
6. Ordens concluídas ou canceladas não podem ser reabertas nem alteradas.
7. A soma do relatório considera somente ordens concluídas, não pagamentos recebidos. O período considera a data de abertura da ordem.
8. O e-mail do cliente deve ser único; o usuário precisa estar autenticado para acessar dados.

### Modelagem relacional

```mermaid
erDiagram
 CLIENTES ||--o{ EQUIPAMENTOS : possui
 EQUIPAMENTOS ||--o{ ORDENS_SERVICO : recebe
 CLIENTES {
   bigint id PK
   string nome
   string email UK
   string telefone
 }
 EQUIPAMENTOS {
   bigint id PK
   bigint cliente_id FK
   string tipo
   string modelo
   string serie
 }
 ORDENS_SERVICO {
   bigint id PK
   bigint equipamento_id FK
   string defeito
   string diagnostico
   decimal valor
   string status
   datetime abertura
   datetime encerramento
   string operador
 }
 USUARIOS {
   bigint id PK
   string login UK
   string senha_hash
   string perfil
 }
```

A ordem guarda o login do operador de abertura como texto, sem chave estrangeira para usuários. Cliente e equipamento são consultados pelo relacionamento; não são snapshots históricos.

### Caso de uso UC01 — Abrir e acompanhar ordem de serviço

**Ator:** funcionário ou administrador. **Pré-condições:** autenticação válida e equipamento cadastrado. **Objetivo:** registrar e acompanhar o atendimento de um equipamento.

Fluxo principal:

1. O usuário acessa o módulo Ordens de serviço.
2. Seleciona o equipamento e informa o defeito relatado.
3. O sistema valida os dados e registra a ordem aberta.
4. O usuário seleciona Atualizar e muda o status para Em andamento.
5. O técnico informa o diagnóstico e o valor do serviço.
6. O usuário seleciona Concluída e confirma a atualização.
7. O sistema registra o encerramento e disponibiliza a ordem nas consultas.

Fluxos alternativos: equipamento inexistente ou dados inválidos impedem a abertura; conclusão sem diagnóstico é rejeitada; transição inválida e alteração de ordem encerrada são rejeitadas; administrador pode cancelar a ordem antes do encerramento.

Pós-condição: ordem persistida, consultável após o reinício da aplicação e contabilizada nos relatórios conforme o status.

```mermaid
stateDiagram-v2
 [*] --> ABERTA
 ABERTA --> EM_ANDAMENTO
 EM_ANDAMENTO --> CONCLUIDA
 ABERTA --> CANCELADA
 EM_ANDAMENTO --> CANCELADA
 CONCLUIDA --> [*]
 CANCELADA --> [*]
```

## 4. Codificação das funcionalidades

O projeto contém uma API REST com Spring Boot, controllers, services, entidades e repositories, além de DTOs com Bean Validation. O front-end em HTML5, CSS3 e JavaScript usa fetch para consumir a API. Spring Security implementa login, autorização por perfil, proteção CSRF e hash BCrypt de senhas. MySQL armazena clientes, equipamentos, ordens e usuários. A interface apresenta formulários de cadastro, consultas, atualização de ordens e relatórios com filtros.

A aplicação foi projetada para ser simples, sem pagamentos, estoque de peças, implantação externa ou recuperação de senha. Testes automatizados foram incluídos; resultados de execução devem ser preenchidos após a validação local, sem presumir sucesso.

## 5. Entrega e avaliação

O código-fonte completo deve ser disponibilizado no GitHub, junto com o README e as instruções de configuração e execução. O roteiro de demonstração e o checklist permitem confirmar os requisitos. Antes da publicação, execute os testes e valide as operações com MySQL e navegador. O repositório ainda precisa ser publicado pelo acadêmico.

Referência: orientações da atividade avaliativa Projeto de Desenvolvimento de Sistema — Estudo de caso, UERN, julho de 2025, páginas 2 a 11.
