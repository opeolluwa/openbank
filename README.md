# Openbank 

Building Banking system 

## Local development

### Customers service
Start the customers Postgres dependency:

```bash
just customers-db
```

Stop/logs:

```bash
just customers-db-stop
just customers-db-logs
```

The compose file lives at `customers/docker-compose.yaml`.
