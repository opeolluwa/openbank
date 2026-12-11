set shell := ["bash", "-cu"]

compose := "docker compose"

run-customers-db:
    {{compose}} --profile customers up -d postgres

stop-customers-db:
    {{compose}} --profile customers down

logs-customers-db:
    {{compose}} --profile customers logs -f postgres
