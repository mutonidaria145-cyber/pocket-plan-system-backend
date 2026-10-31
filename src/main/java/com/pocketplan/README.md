# PocketPlan Backend

**Student:** MUTONI Dalia  
**Student ID:** 27521  
**Course:** INSY 8322 – Web Technology and Internet

## Run

1. Create the MySQL database:

```sql
CREATE DATABASE pocketplan;
```

2. Update `src/main/resources/application.properties` with your MySQL credentials.
3. Open the project terminal and run:

```bash
mvn spring-boot:run
```

4. API runs at: http://localhost:8081

## Endpoints

| ID | Method | Path |
|---|---|---|
| A2 | POST | `/api/categories/save` |
| A2 | GET | `/api/categories/all` |
| A2 | GET | `/api/categories/{id}` |
| A2 | PUT | `/api/categories/update/{id}` |
| A2 | DELETE | `/api/categories/delete/{id}` |
| A2 | POST | `/api/cards/save` |
| A2 | POST | `/api/wallets/save` |
| A2 | POST | `/api/students/save` |
| A2 | POST | `/api/expenses/save` |
| B1 | GET | `/api/students/by-last-name?lastName=mutoni` |
| B2 | GET | `/api/expenses/by-status?status=PLANNED` |
| B3 | GET | `/api/expenses/between?start=2026-10-01&end=2026-10-31` |
| C1 | GET | `/api/wallets/by-category?name=food` |
| C2 | GET | `/api/cards/free` |
| C3 | GET | `/api/categories/unused` |
| C4 | GET | `/api/students/of-wallet/{walletId}` |
| D1 | POST | `/api/expenses/save` |
| D2 | PATCH | `/api/expenses/{id}/status?status=PENDING` |
| D3 | PUT | `/api/wallets/{walletId}/categories/{categoryId}` |
| D4 | PATCH | `/api/wallets/{walletId}/card?cardNumber=4` |
| E1 | POST | `/api/spending-reviews/save?expenseId=...` |
| E2 | GET | `/api/spending-reviews/student/{phone}` |
| E3 | DELETE | `/api/spending-reviews/delete/{id}` |
| F1 | GET | `/api/expenses/stats/by-status` |
| F2 | PATCH | `/api/expenses/cancel-day?walletId=...&date=2026-10-20` |
| +5 | GET | `/api/dashboard/summary` |
| Bonus | GET | `/api/expenses/page?page=0&size=5&sort=expenseDate,desc` |

## Database

This project uses MySQL.