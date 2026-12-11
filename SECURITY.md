# Segurança

Este é um **projeto de portfólio com dados fictícios**. Ele foi endurecido e testado, mas não foi auditado por terceiros nem posto em produção. Leia os limites abaixo antes de usar com dados reais.

## Como reportar uma vulnerabilidade

Use o **Private vulnerability reporting** do GitHub (aba *Security* → *Report a vulnerability*). Não abra issue pública com detalhes de exploração.

## O que o projeto faz

- **Sem cadastro público.** `/api/auth/registrar` e `/api/usuarios/**` exigem perfil ADMIN. O primeiro ADMIN é criado a partir de `ADMIN_LOGIN`/`ADMIN_PASSWORD` (senha de no mínimo 10 caracteres), só se não houver nenhum usuário. Não existe senha padrão.
- **Perfis.** OPERADOR lê e grava; só ADMIN exclui (`DELETE /api/**`) e gerencia usuários. Quem tenta se promover a ADMIN no registro recebe 403.
- **JWT sem valor padrão.** Sem `JWT_SECRET` com 32 bytes ou mais, a aplicação **não inicia**. Token expira em 1 h por padrão.
- **Limite de tentativas de login:** 5 falhas em 10 minutos por IP, depois 429. Usuário inexistente e senha errada devolvem a mesma resposta.
- **Senhas** com BCrypt; o hash nunca sai nas respostas (DTOs).
- **Erros** não vazam mensagem nem stack trace; só `/actuator/health` é público, sem detalhes.
- **Docker:** a API só escuta em `127.0.0.1`, o MySQL não publica porta no host, a aplicação usa um usuário de banco sem privilégio de root e o Compose se recusa a subir sem as senhas no `.env`.
- **CI:** testes, build da imagem e varredura de segredos (gitleaks); Dependabot para Maven, Docker e Actions.

## Limites conhecidos (honestos)

1. **Sem isolamento por empresa (multi-tenant).** Qualquer usuário autenticado enxerga todos os devedores, dívidas e acordos. Para uso real com mais de uma empresa isso precisa ser construído.
2. **Entidades devolvidas direto pelos controllers**, incluindo CPF/CNPJ de devedores. Falta uma camada de DTOs por recurso e mascaramento de documentos.
3. **Token em `sessionStorage`**: exposto a XSS se alguma página injetar HTML não confiável. E o JWT é *stateless*: não dá para revogar um token antes de expirar.
4. **Limitador em memória e por IP.** Reinicia com a aplicação, não é compartilhado entre instâncias e depende de o IP real chegar à aplicação (atrás de proxy, configure o encaminhamento do IP de origem corretamente).
5. **CSRF desativado**, o que é adequado para API *stateless* com token em cabeçalho, mas deixa de ser se um dia migrar para cookies.
6. **Sem TLS embutido.** Coloque um proxy HTTPS na frente antes de expor.
7. **Sem LGPD pronta:** sem trilha de auditoria de acesso, política de retenção ou anonimização.
8. **Docker/Compose não foram executados** no ambiente em que isto foi preparado (sem daemon). A imagem é construída no CI, mas o fluxo completo com MySQL real só foi exercitado em testes com H2.
9. **Frontend de demonstração:** a landing não conversa com a API (exceto o formulário de login), e o painel não existe.
10. Dependências: verifique os alertas do Dependabot; versões congeladas envelhecem.
