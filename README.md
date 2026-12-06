# API de Reservas de Salas (projeto de referência do simulado)

Java 17 · Spring Boot 3.3 · Spring Data JPA · Spring Security (HTTP Basic) · Flyway · PostgreSQL

## Como rodar

```bash
docker compose up -d        # sobe o PostgreSQL vazio (banco "reservas")
mvn spring-boot:run         # ou o botão Run da IDE
```

Usuário: `avaliador` · Senha: `senai123`.
Os testes manuais estão em `requests.http` (IntelliJ ou extensão REST Client do VS Code).

## Estrutura

```
controller/   recebe HTTP, valida o corpo (@Valid), escolhe o status de resposta. Sem regra de negócio.
service/      regras de negócio e transações.
repository/   Spring Data JPA (consulta de conflito e filtros).
model/        entidades JPA (Sala, Reserva) e enum StatusReserva.
dto/          o que entra e sai da API (classes com getters/setters). Entidades nunca vão para o JSON.
exception/    exceções de domínio + @RestControllerAdvice que as traduz em HTTP.
config/       SecurityConfig.
resources/db/migration/   V1 (salas) e V2 (reservas + FK).
```

## Decisões de HTTP (a prova avalia isso)

| Situação | Status |
|---|---|
| Criou sala / reserva | 201 + header Location |
| Consultas, atualização, cancelamento | 200 |
| Corpo inválido (@Valid), JSON mal formado, `?status=XYZ`, id não numérico | 400 |
| Sem credenciais ou credenciais erradas | 401 |
| Sala ou reserva inexistente | 404 |
| Horário em conflito; cancelar reserva já cancelada ou concluída | 409 |
| Sala inativa; capacidade excedida; início não anterior ao término | 422 |

Cancelamento: `PATCH /reservas/{id}/cancelamento` (muda só o status; não é DELETE, pois a reserva continua existindo).

## Regra de conflito

`existeConflito` em `ReservaRepository` (JPQL com `@Query`): mesma sala + status AGENDADA + `inicioExistente < fimNovo` e `fimExistente > inicioNovo`.
Com `<` e `>` (sem "ou igual"), 14h–16h e 16h–18h não conflitam.
Na atualização usa-se `existeConflitoExceto`, que ignora a própria reserva (`r.id <> :reservaId`).
Os parâmetros são nomeados (`:inicio`, `:fim`), então a ordem dos argumentos não confunde como nos métodos derivados.

## Escolhas que eu fiz onde o enunciado não define

- `ativa` ausente no cadastro da sala: assume `true`.
- Atualizar reserva que não está AGENDADA: não checa conflito (ela não ocupa a sala).
- `salaId` inexistente no cadastro/atualização de reserva: 404.
- O objeto `sala` dentro de reserva sempre traz `id`, `nome` e `localizacao` (no exemplo da listagem vem só `id` e `nome`; o excedente é inofensivo, mas dá para criar um DTO separado se quiser seguir à risca).
- `ddl-auto=none`: o schema só muda por migration. Dá para usar `validate` para o Hibernate conferir entidades x tabelas.

## Ordem sugerida para a prova

1. Projeto + dependências + `application.properties` + migrations V1/V2 → rodar e ver o Flyway criar as tabelas.
2. Entidades e repositories.
3. Security + `/status` → conferir 200 sem login e 401 nas demais.
4. Salas (POST, GET, GET id).
5. Reservas: POST com todas as regras → depois GET com filtros → PUT → PATCH.
6. `GlobalExceptionHandler` e mensagens de validação.
7. Roteiro final de testes do próprio enunciado, com banco vazio.

Observação: o projeto foi escrito sem poder compilar no ambiente em que foi gerado. Se aparecer erro de compilação ou de inicialização, é justamente um bom exercício para depurar.
