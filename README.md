# controle-gastos-backend (LEGADO)

Este projeto Spring Boot é **legado** e **não é usado** pelo app controle-gastos-app.

## Configuração

As credenciais do banco não ficam mais no código. Defina as variáveis de ambiente:

- `DB_URL` (ex.: `jdbc:postgresql://host:5432/banco`)
- `DB_USERNAME`
- `DB_PASSWORD`

`spring.jpa.hibernate.ddl-auto=validate`: a aplicação nunca altera o schema do banco.

## Aviso de segurança

A credencial antiga do banco PostgreSQL no Render **continua no histórico do git**
(commits anteriores de `application.properties`). Ela deve ser considerada vazada e
**precisa ser rotacionada no Render** (gerar nova senha / novo usuário do banco).
Remover do código atual não remove do histórico.
