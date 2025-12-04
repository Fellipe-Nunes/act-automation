# QA API - Dog API (https://dog.ceo/dog-api/)

Automação de testes de API usando REST Assured + JUnit.

## Stack

- Java 11+ (recomendado Java 17)
- Gradle
- JUnit Jupiter
- REST Assured
- Hamcrest

## Como rodar

Na raiz do projeto:

```bash
gradle test
```

Os testes consomem diretamente o endpoint público:

- `https://dog.ceo/api`

## O que é validado

- `GET /breeds/list/all`
  - Status 200
  - `status = "success"`
  - `message` contém ao menos uma raça

- `GET /breed/{breed}/images` (raça válida)
  - Status 200
  - `status = "success"`
  - `message` contém uma lista não vazia

- `GET /breed/{breed}/images` (raça inválida)
  - Status 404
  - `status` indica erro (`"error"` ou `"fail"`)

- `GET /breeds/image/random`
  - Status 200
  - `status = "success"`
  - `message` é uma URL iniciando com `http`
