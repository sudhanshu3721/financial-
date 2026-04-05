## Quick Test Cases (Using Pre-loaded Data)

I have pre-configured the system with 3 users to demonstrate Access Control:
- **User 1 (Admin):** `userId=1` (Full Access)
- **User 2 (Analyst):** `userId=2` (View + Summary)
- **User 3 (Viewer):** `userId=3` (View Only)

### Test 1: Accessing the Dashboard (Analyst/Admin Only)
**URL:** `GET http://localhost:8081/api/finance/summary?userId=2`
- **Expected Result:** JSON object with `totalIncome`, `totalExpenses`, and `netBalance`.
- **Logic Check:** Change `userId=3`. You should receive a `403 Forbidden` error.

### Test 2: Viewing Transactions (All Roles)
**URL:** `GET http://localhost:8081/api/finance/records?userId=3`
- **Expected Result:** A list of all financial entries from the H2 database.

### Test 3: Creating a Record (Admin Only)
**URL:** `POST http://localhost:8081/api/finance/records?userId=1`
**Body (JSON):**
```json
{
  "amount": 1500.00,
  "type": "EXPENSE",
  "category": "Travel",
  "description": "Business Trip to Bangalore"
}
