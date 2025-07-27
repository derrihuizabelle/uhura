# UHURA API

Uma API REST simples em Clojure usando Ring e Compojure.

## Funcionalidades

- CRUD completo para usuários
- Endpoints JSON
- Status de saúde da API
- Tratamento de erros

## Requisitos

- Java 8 ou superior
- Leiningen

## Como executar

1. Instale as dependências:
```bash
lein deps
```

2. Execute o servidor de desenvolvimento:
```bash
lein run
```

O servidor será iniciado na porta 3000. Para usar uma porta diferente:
```bash
lein run 8080
```

## Endpoints disponíveis

### Status da API
- `GET /health` - Retorna o status da API

### Usuários
- `GET /users` - Lista todos os usuários
- `GET /users/:id` - Busca um usuário específico
- `POST /users` - Cria um novo usuário
- `PUT /users/:id` - Atualiza um usuário existente
- `DELETE /users/:id` - Remove um usuário

## Exemplos de uso

### Criar um usuário
```bash
curl -X POST http://localhost:3000/users \
  -H "Content-Type: application/json" \
  -d '{"name": "João Silva", "email": "joao@example.com", "age": 30}'
```

### Listar usuários
```bash
curl http://localhost:3000/users
```

### Buscar um usuário específico
```bash
curl http://localhost:3000/users/1
```

### Atualizar um usuário
```bash
curl -X PUT http://localhost:3000/users/1 \
  -H "Content-Type: application/json" \
  -d '{"name": "João Santos", "email": "joao.santos@example.com", "age": 31}'
```

### Deletar um usuário
```bash
curl -X DELETE http://localhost:3000/users/1
```

### Verificar status da API
```bash
curl http://localhost:3000/health
```

## Estrutura do projeto

```
uhura/
├── project.clj          # Configuração do projeto
├── src/
│   └── uhura/
│       └── core.clj     # Código principal da API
└── README.md           # Este arquivo
```

## Build para produção

Para gerar um JAR executável:
```bash
lein uberjar
```

Para executar o JAR:
```bash
java -jar target/uberjar/uhura-0.1.0-SNAPSHOT-standalone.jar
``` 
