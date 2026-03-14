# 📦 Stock Optimizer API

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.3-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)

API REST para monitoramento e otimização de estoque com foco na **redução de capital parado**. O sistema detecta automaticamente produtos com estoque baixo ou sem movimentação, gera alertas e relatórios de priorização por valor imobilizado.

---

## 🎯 Funcionalidades

- Cadastro e gerenciamento de produtos com SKU único por categoria
- Registro de movimentações de estoque (entrada e saída)
- Motor de alertas automático com verificação agendada a cada hora
- Auto-resolução de alertas quando o estoque é normalizado
- Relatórios de capital parado com ranking por valor
- Documentação interativa via Swagger UI
- Respostas padronizadas com `ApiResponse<T>` em todos os endpoints

---

## 🛠️ Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 21 |
| Spring Boot | 4.0.3 |
| Spring Data JPA | 4.0.3 |
| Hibernate ORM | 7.2.4 |
| MySQL Connector | 9.6.0 |
| Springdoc OpenAPI | 2.8.6 |
| Lombok | 1.18.42 |
| HikariCP | 7.0.2 |

---

## 🚀 Como rodar o projeto

### Pré-requisitos

- Java 21+
- Maven 3.8+
- MySQL 8.0+

### Configuração

1. Clone o repositório:

```bash
git clone https://github.com/bruunosiilva/stock-optimizer-api.git
cd stock-optimizer-api
```

2. Configure o banco de dados no `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/stock_optimizer_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

3. Execute o projeto:

```bash
mvn spring-boot:run
```

O banco de dados e as tabelas são criados automaticamente na primeira execução.

4. Acesse a documentação:

```
http://localhost:8080/swagger-ui.html
```

---

## 📋 Endpoints

### Produtos

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `POST` | `/api/products` | Cadastrar produto |
| `GET` | `/api/products` | Listar todos os produtos |
| `GET` | `/api/products/{id}` | Buscar produto por ID |
| `PUT` | `/api/products/{id}` | Atualizar produto |
| `DELETE` | `/api/products/{id}` | Remover produto |
| `GET` | `/api/products/category/{category}` | Listar por categoria |

### Movimentações

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `POST` | `/api/movements` | Registrar movimentação (ENTRY/EXIT) |
| `GET` | `/api/movements/product/{productId}` | Listar movimentações do produto |

### Alertas

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/api/alerts` | Listar alertas ativos |
| `GET` | `/api/alerts/product/{productId}` | Alertas de um produto |
| `PATCH` | `/api/alerts/{id}/resolve` | Resolver alerta manualmente |
| `POST` | `/api/alerts/check` | Disparar verificação manual |

### Relatórios

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/api/reports/summary` | Resumo geral do estoque |
| `GET` | `/api/reports/idle-stock?days=30` | Produtos parados (ranking por valor) |
| `GET` | `/api/reports/low-stock` | Produtos abaixo do estoque mínimo |

---

## 📊 Exemplo de uso

### Cadastrar produto

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Cabo HDMI 2m",
    "sku": "CAB-HDMI-001",
    "category": "Cabos",
    "quantity": 50,
    "minimumStock": 10,
    "unitPrice": 29.90
  }'
```

### Resposta padrão

```json
{
  "success": true,
  "message": "Produto cadastrado com sucesso",
  "data": {
    "id": 1,
    "name": "Cabo HDMI 2m",
    "sku": "CAB-HDMI-001",
    "category": "Cabos",
    "quantity": 50,
    "minimumStock": 10,
    "unitPrice": 29.90,
    "createdAt": "2026-03-14T17:26:24.351514",
    "updatedAt": "2026-03-14T17:26:24.351514"
  },
  "timestamp": "2026-03-14T17:26:24.560755"
}
```

### Relatório de capital parado

```bash
curl http://localhost:8080/api/reports/idle-stock?days=30
```

```json
{
  "success": true,
  "message": "Relatório de estoque parado gerado com sucesso",
  "data": [
    {
      "name": "Teclado Mecânico",
      "sku": "TEC-MEC-003",
      "quantity": 20,
      "unitPrice": 199.90,
      "totalValue": 3998.00,
      "idleSinceDays": 30
    }
  ]
}
```

---

## 🏗️ Arquitetura

```
com.bruunosiilva.stockoptimizer
├── controller/       # Endpoints REST
├── service/          # Regras de negócio
├── repository/       # Interfaces Spring Data JPA
├── model/            # Entidades JPA
├── dto/              # Objetos de transferência
├── scheduler/        # Verificação automática de estoque
├── exception/        # Handler global de erros
└── config/           # Swagger e CORS
```

### Tipos de alerta

| Tipo | Descrição |
|------|-----------|
| `LOW_STOCK` | Quantidade atual abaixo do estoque mínimo configurado |
| `IDLE_STOCK` | Produto sem movimentação há mais de N dias |
| `EXCESS_CAPITAL` | Capital excessivamente imobilizado em estoque |

---

## 👤 Autor

**Bruno Silva**  
[![GitHub](https://img.shields.io/badge/GitHub-bruunosiilva-181717?style=flat&logo=github)](https://github.com/bruunosiilva)
