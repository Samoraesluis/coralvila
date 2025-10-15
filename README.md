# Coral Musical - Java JSP + Servlets (Tomcat)

Estrutura mínima de um sistema para gerenciar um coral: coristas, músicos, agenda, presença e relatórios.

## Como usar
1. Ajuste o arquivo `WEB-INF/classes/db.properties` com as credenciais do seu banco MySQL.
2. Execute o script SQL `database/schema.sql` para criar as tabelas.
3. Gere o WAR com `mvn clean package` (ou importe o projeto no Eclipse/IntelliJ).
4. Copie o WAR para Tomcat `webapps/` e reinicie o Tomcat.

## Observações
- Projeto esqueleto: contém Servlets básicos, JSPs e DAO simples usando JDBC.
- Substitua e expanda conforme necessidade (validações, autenticação, upload, etc).
# coralvila
