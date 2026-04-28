# Stock Market Simulation Service

A simplified stock market REST API built with Spring Boot. The system supports wallets that can own stocks, a bank acting as the sole liquidity provider, and an audit log of all wallet operations.

## Architecture

- **2 application instances** behind an **Nginx** load balancer for high availability — killing one instance via `POST /chaos` leaves the service running
- **PostgreSQL** as the shared database
- All components run in **Docker**

```
Client → Nginx (port XXXX) → app1
                           → app2
                               ↓
                          PostgreSQL
```

## Prerequisites

- Docker (with Compose v2)

No Java installation required — the app is built inside Docker.

## Starting the Service

### Linux / macOS

```sh
sh start.sh 8080
```

### Windows (Command Prompt)

```bat
start.bat 8080
```

The port argument is optional and defaults to `8080`.  
Once started, the API is available at `http://localhost:PORT`.

## Stopping the Service

```sh
docker compose down
```

## API Reference

### Bank

#### `GET /stocks`
Returns the current state of the bank.

**Response `200`:**
```json
{
  "stocks": [
    { "name": "AAPL", "quantity": 99 },
    { "name": "TSLA", "quantity": 5 }
  ]
}
```

#### `POST /stocks`
Sets (replaces) the full state of the bank.

**Request body:**
```json
{
  "stocks": [
    { "name": "AAPL", "quantity": 99 },
    { "name": "TSLA", "quantity": 5 }
  ]
}
```

**Response:** `200 OK`

---

### Wallets

#### `POST /wallets/{wallet_id}/stocks/{stock_name}`
Buy or sell a single stock. Wallet is created automatically if it doesn't exist.

**Request body:**
```json
{ "type": "buy" }
```
or
```json
{ "type": "sell" }
```

| Condition | Response |
|---|---|
| Stock doesn't exist in the bank | `404 Not Found` |
| Buy — bank has no stock available | `400 Bad Request` |
| Sell — wallet has no stock to sell | `400 Bad Request` |
| Success | `200 OK` |

#### `GET /wallets/{wallet_id}`
Returns the current state of the wallet.

**Response `200`:**
```json
{
  "id": "wallet123",
  "stocks": [
    { "name": "AAPL", "quantity": 3 },
    { "name": "TSLA", "quantity": 1 }
  ]
}
```

**Response `404`** if wallet doesn't exist.

#### `GET /wallets/{wallet_id}/stocks/{stock_name}`
Returns the quantity of a specific stock in a wallet.

**Response `200`:** `3`

**Response `404`** if wallet doesn't exist.

---

### Audit Log

#### `GET /log`
Returns the full audit log of all successful wallet operations in order of occurrence. Bank operations (`POST /stocks`) are not logged.

**Response `200`:**
```json
{
  "log": [
    { "type": "buy",  "wallet_id": "wallet123", "stock_name": "AAPL" },
    { "type": "sell", "wallet_id": "wallet123", "stock_name": "AAPL" }
  ]
}
```

---

### Chaos

#### `POST /chaos`
Kills the instance serving this request. The other instance continues serving traffic.

---

## Design Notes

- Stock price is fixed at 1 — no price fluctuation
- Wallet balance is not tracked — no funds management
- The bank is the sole liquidity provider
- Initially there are no wallets and the bank is empty
- Buy/sell operations are executed immediately
