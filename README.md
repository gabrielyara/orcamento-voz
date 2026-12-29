# Orçamento por Voz com Spring AI

API de orçamento financeiro que recebe um comando de voz, executa a ação e responde em áudio.

## Fluxo
Áudio → transcrição → ChatClient → Tool Calling → banco H2 → síntese de voz

## Tecnologias
Java 21, Spring Boot 4.1, Spring AI 2.0 (OpenAI), Spring Data JPA e H2.

## Organização
- `domain`: entidade, regras e repositório
- `application`: casos de uso
- `ai`: assistente e ferramentas
- `web`: endpoints REST

## Como executar
Requer Java 21, Maven e uma chave da API da OpenAI (o uso é pago).

    export OPENAI_API_KEY="sua-chave"      # PowerShell: $env:OPENAI_API_KEY="sua-chave"
    mvn spring-boot:run

## Endpoints
    curl -X POST localhost:8080/assistente/texto -H "Content-Type: application/json" \
      -d '{"texto":"Gastei 35 reais no almoço"}'

    curl -X POST localhost:8080/assistente/voz -F "audio=@comando.mp3" --output resposta.mp3

    curl localhost:8080/transacoes

A voz da resposta é gerada por inteligência artificial.
