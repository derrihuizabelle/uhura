# uhura

A small Clojure API that will rewrite technical text in plain language, so that product managers, designers or clients can read it.

> Work in progress (July 2025). This was my first Clojure API built from scratch. The HTTP layer and the prompt work. The call to the language model is not written yet, so `/translate` returns the prompt it would send.

## Stack

Clojure 1.11, Ring, Jetty, Compojure, ring-json, Leiningen.

## Structure

Organized as ports and adapters (hexagonal):

```
src/uhura/
├── core.clj                     # server start, JSON middleware
├── ports/http_server.clj        # routes
├── adapters/http_in.clj         # validates the request body
├── adapters/http_out.clj        # (empty) will shape the response
└── controllers/translation.clj  # builds the prompt; LLM call goes here
```

## Endpoints

| Method | Path | What it does |
|---|---|---|
| `GET` | `/health` | Status and timestamp |
| `POST` | `/translate` | Body `{"text": "..."}`. Returns 400 if `text` is not a string. |

```bash
lein run            # port 3000; `lein run 8080` for another port

curl -X POST localhost:3000/translate \
  -H 'Content-Type: application/json' \
  -d '{"text": "We added a retry with exponential backoff to the consumer."}'
```

## Next steps

- Call a language model API from `controllers/translation.clj`
- Fill `adapters/http_out.clj` and return 400 (not 500) for invalid input
- Add tests
