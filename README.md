# Payments Core API

API para processamento de transações e recebíveis (payables) de merchants, desenvolvida utilizando **Java**, **Spring Boot** e **PostgreSQL**.

O sistema permite:
- Criar transações de pagamento (débito e crédito)
- Gerar automaticamente os recebíveis (payables) do merchant
- Consultar o resumo de recebíveis por período

---

## 🧠 Regras de Negócio

### Transações
Uma transação contém:
- Valor
- Descrição
- Método de pagamento (`DEBIT_CARD` ou `CREDIT_CARD`)
- Dados do cartão (armazena **apenas os últimos 4 dígitos**)
- Merchant ID

> ⚠️ Por segurança, o número completo do cartão **não é persistido**.

---

### Payables (Recebíveis)

Ao criar uma transação, um recebível é gerado automaticamente seguindo as regras:

#### Débito
- Status: `PAID`
- Data de pagamento: **D + 0**
- Taxa: **2%**

#### Crédito
- Status: `WAITING_FUNDS`
- Data de pagamento: **D + 30**
- Taxa: **4%**

Exemplo:
- Transação de R$ 100,00 no crédito
- Taxa: R$ 4,00
- Total a receber: R$ 96,00

---

## 📊 Endpoint de Resumo de Recebíveis

Endpoint que retorna o resumo financeiro de um merchant em um período:

- Total de recebíveis pagos
- Total de taxas cobradas nos recebíveis pagos
- Total a receber no futuro

---

## 🏗️ Arquitetura e Estrutura

O projeto segue uma arquitetura em camadas, priorizando simplicidade e separação de responsabilidades:

```text
controller/      → Camada REST
service/         → Regras de negócio
factory/         → Criação de Payables
repository/      → Persistência (JPA)
model/
 ├─ entity/      → Entidades de domínio
 ├─ dto/         → DTOs de request/response
 └─ enums/       → Enums de domínio
exception/       → Exceções e handler global
```

### 🚀 Como executar o projeto

Pré-requisitos

* Java 17+
* Maven
* PostgreSQL

Na raiz do projeto, execute o comando:

```
docker-compose up
```

Acesse o Swagger da aplicação:

```
http://localhost:8080/swagger-ui/index.html#/
```

Transação de pagamento:

```http request
POST /api/transaction
{
    "amount": "89.90",
    "description": "T-Shirt Black/M",
    "paymentMethod": "DEBIT_CARD",
    "cardNumber": "4742332262508528",
    "cardHolder": "Maria Silva",
    "cardExpiration": "2027-03",
    "cardCvv": "432",
    "merchantId": 321
}
```

```http response
200 OK
{
    "transactionId": "54e3b346-3ad8-4a6d-a85a-a7dbc5680150",
    "amount": 89.90,
    "description": "T-Shirt Black/M",
    "paymentMethod": "DEBIT_CARD",
    "cardLastFourDigits": "8528"
}
```

Resumo de Recebíveis:

```http request
GET /api/payables/summary?merchantId=321&startDate=2025-12-01&endDate=2026-12-01

```

```http response
200 OK
{
    "totalPaid": 176.20,
    "totalFees": 3.60,
    "totalWaitingFunds": 0
}
```
