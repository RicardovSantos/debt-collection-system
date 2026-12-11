<p align="center"><img src="docs/images/banner.svg" alt="debt-collection-system" width="100%"></p>

# debt-collection-system

API REST para gestão de cobranças: devedores, dívidas, negociações, acordos, parcelas e pagamentos. Projeto de portfólio feito com **Java 21, Spring Boot 4, Spring Security (JWT), JPA e MySQL**, com um frontend estático de demonstração.

> **Dados 100% fictícios.** Nenhuma pessoa, empresa, foto ou telefone reais. Os depoimentos da landing são inventados e o número de WhatsApp é um placeholder.

![Camadas de segurança](docs/images/fluxo-seguranca.svg)

## O que tem de interessante aqui

- Autenticação JWT com **perfis ADMIN/OPERADOR**, sem cadastro público e sem senha ou chave padrão (a aplicação não inicia sem `JWT_SECRET` forte).
- **Limite de tentativas** de login (429) e resposta idêntica para usuário inexistente e senha errada.
- **29 testes automatizados**, incluindo testes de integração que exercitam as regras de acesso de ponta a ponta, ; as regras críticas (DELETE só ADMIN, limitador, tamanho do segredo, registro restrito) foram validadas removendo-as uma a uma e conferindo que os testes falham.
- Docker Compose que **recusa subir sem senhas**, não expõe o banco e escuta só em localhost.
- CI com testes, build da imagem e varredura de segredos.

## Stack

| Camada | Tecnologia |
| --- | --- |
| Backend | Java 21, Spring Boot 4.0.3, Spring Security, jjwt 0.12, Data JPA, Validation, Actuator |
| Banco | MySQL 8 (testes com H2 em memória) |
| Frontend | HTML, CSS e JS puro (`frontend/`) |
| Build / CI | Maven, GitHub Actions, gitleaks, Dependabot |

## Como rodar

```bash
cp .env.example .env
# preencha .env: DB_USERNAME, DB_PASSWORD, DB_ROOT_PASSWORD, JWT_SECRET (>= 32 caracteres),
# ADMIN_LOGIN e ADMIN_PASSWORD (>= 10 caracteres)
# gerar chave:  openssl rand -hex 32
docker compose up --build
```

A API sobe em `http://127.0.0.1:8080`. O primeiro ADMIN é criado a partir de `ADMIN_LOGIN`/`ADMIN_PASSWORD`; depois do primeiro acesso, remova essas duas variáveis. Para o frontend, sirva `frontend/` em `http://localhost:5500` (por exemplo `npx serve -l 5500 frontend`).

Testes:

```bash
cd backend/cobranca
mvn test -Dspring.profiles.active=test
```

## Variáveis de ambiente

| Variável | Segredo? | Descrição |
| --- | --- | --- |
| `DB_USERNAME` | não | Usuário do banco usado pela API |
| `DB_PASSWORD` | **sim** | Senha desse usuário |
| `DB_ROOT_PASSWORD` | **sim** | Senha do root do MySQL (só o contêiner do banco) |
| `JWT_SECRET` | **sim** | Chave do JWT, no mínimo 32 caracteres |
| `JWT_EXPIRATION` | não | Validade do token em ms (padrão 3600000) |
| `ADMIN_LOGIN` / `ADMIN_PASSWORD` | **sim** (senha) | Primeiro administrador, só criado se não houver usuários |
| `CORS_ALLOWED_ORIGINS` | não | Origens do frontend permitidas |

## Endpoints

Tudo sob `/api`, exceto `POST /api/auth/login` e `GET /actuator/health`, exige `Authorization: Bearer <token>`.

| Recurso | Caminho |
| --- | --- |
| Autenticação | `POST /api/auth/login`; `POST /api/auth/registrar` (ADMIN) |
| Usuários | `/api/usuarios` (ADMIN) |
| Negócio | `/api/devedores`, `/dividas`, `/negociacoes`, `/acordos`, `/parcelas`, `/pagamentos`, `/comprovantes`, `/empresas`, `/funcionarios`, `/historico-negociacao`, `/permissoes`, `/usuario-permissoes` |

`DELETE` em qualquer recurso exige ADMIN.

## Estrutura

```
backend/cobranca/src/main/java/com/cobranca/
  controller/  dto/  exception/  model/  repository/  security/  service/
frontend/      landing de demonstração + página de login
docs/images/   banner e diagrama
```

## Segurança

Leia [SECURITY.md](SECURITY.md): lista o que foi feito e, com a mesma ênfase, os **limites conhecidos** (sem multi-tenant, entidades expostas direto, token em `sessionStorage`, Docker não exercitado fora do CI).

## Licença

MIT. Veja [LICENSE](LICENSE).
