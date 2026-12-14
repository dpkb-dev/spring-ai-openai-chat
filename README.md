# Spring AI OpenAI Chat

A small chat app built with Spring Boot and Spring AI that talks to OpenAI `gpt-4o-mini`. It is the upgraded version of [spring-ai-ollama-chat](https://github.com/dpkb-dev/spring-ai-ollama-chat): same Java code, new provider, new Spring AI version.

## Features

- REST endpoint to ask the model a question (`GET` and `POST /api/chat/ask`)
- Simple chat page served with Thymeleaf (`/chat`)

## Tech stack

| Part | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.5.10 |
| Spring AI | 1.1.8 (`spring-ai-starter-model-openai`) |
| Model | OpenAI `gpt-4o-mini` |

## Run locally

1. Set your OpenAI key as the environment variable `OPENAI_API_KEY`.
2. Start the app:
   ```
   ./mvnw spring-boot:run
   ```
3. Try it:
   - Browser: `http://localhost:8080/chat`
   - API: `http://localhost:8080/api/chat/ask?question=What is Spring AI?`

## Endpoints

| Method | Path | What it does |
|---|---|---|
| GET | `/`, `/chat` | Chat page |
| GET, POST | `/api/chat/ask` | Sends the question to the model and returns the answer |

## Upgrade notes (from the Ollama version)

| What | Before | After |
|---|---|---|
| Spring AI | `1.0.0-M5` (milestone) | `1.1.8` (stable, on Maven Central) |
| Starter | `spring-ai-ollama-spring-boot-starter` | `spring-ai-starter-model-openai` |
| Maven repos | Spring milestone and snapshot repos | none needed |
| Config | `spring.ai.ollama.chat.options.model` | `spring.ai.openai.api-key` and `spring.ai.openai.chat.options.model` |
| Java code | — | no change |

## What I learned

- The service depends only on `ChatClient.Builder`, so changing the provider is a dependency and config change, not a code change
- Spring AI 1.0 renamed the starters to `spring-ai-starter-model-<provider>`; this is the first thing that breaks when you upgrade from a milestone
- Moving from a milestone to a stable release removes the extra Maven repositories
