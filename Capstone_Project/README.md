# Banking and Financial Management System

**Individual Capstone Project**

My name is Aryan Singh. My ID is 2300030048. I am a B.Tech CSE student at KL University.

I built this project to learn full stack development properly. In this project I made both sides myself — the frontend in React and the backend in Java Spring Boot. The frontend talks to the backend using REST APIs, and the backend saves everything in a database.

This is a banking type application. A customer can have savings and current accounts. Money can be deposited, withdrawn and transferred between accounts. There is also a loan section with EMI calculation, a cards section, monthly budget, savings goals, a dashboard with charts, and a reports page where statement can be downloaded in CSV format.

> One important note: all the data in this project is sample data only. This is not a real bank. No real money and no real customer details are used anywhere.

## Tech stack I used

| Part | Technology |
|---|---|
| Frontend | React 18, Vite, Recharts for charts, CSS |
| Backend | Java 17, Spring Boot 3.3, Spring Web, Spring Data JPA |
| Database | H2 in-memory database (can be changed to MySQL) |
| Build tools | Maven for backend, npm for frontend |
| API | REST APIs with JSON |

## Features in my project

- **Dashboard** — total balance, income vs expenses, savings rate, monthly cashflow chart, spending by category chart and recent transactions.
- **Customers and Accounts** — add a new customer and open savings or current account for them.
- **Transactions** — deposit money, withdraw money, and transfer money from one account to another. If balance is less, withdraw will not happen. Transaction history can be searched.
- **Loans** — apply for education, home, personal or vehicle loan. EMI is calculated automatically. There is also a separate EMI calculator. EMI can be paid from the app and progress is shown.
- **Cards** — debit and credit cards with masked number like `**** **** **** 4821`. Card can be frozen and unfrozen.
- **Budget and Goals** — monthly budget for categories like food, travel etc. with progress bar. Savings goals also, money can be added to a goal.
- **Reports** — account statement with total income and expense, and CSV download.
- **How It Works page** — I added one page inside the app where I explained the architecture in simple words. This helped me in viva preparation also.

## How the project works

```
React frontend (localhost:5173)
        |
        |  fetch() calls, JSON data
        v
Spring Boot backend (localhost:8080)
  Controller -> Service -> Repository
        |
        v
Database (H2 / MySQL)
customers, accounts, transactions, loans, cards, budgets, savings_goals
```

Simple flow is like this. User clicks something on React page. React sends a request using `fetch()` from `src/api.js` file. Backend controller receives the request. Then service layer checks the rules, for example balance is enough or not. Then repository saves or reads data from database. Backend sends JSON response back, and React shows the updated data on screen.

In backend I followed layered structure:

- `controller/` — only receives request and returns response. No business logic here.
- `service/` — main logic is here. Balance check, transfer logic, EMI formula, dashboard calculation.
- `repository/` — Spring Data JPA interfaces. Basic CRUD queries are generated automatically.
- `model/` — entity classes. Each class becomes one table in database.
- `dto/` — request and response objects. Validation is also done here, like amount should be positive.
- `exception/` — custom exceptions and one global handler. This gives clean JSON error, like 404 for not found and 400 for insufficient balance.
- `config/` — CORS setting for React and sample data seeder.

## Database tables

| Table | Main columns | Relation |
|---|---|---|
| `customers` | id, name, email, phone, city | one customer can have many accounts, loans and cards |
| `accounts` | id, account_number, account_type, balance, status, customer_id | many accounts belong to one customer |
| `transactions` | id, account_id, type, amount, category, description, balance_after, created_at | many transactions belong to one account |
| `loans` | id, customer_id, loan_type, principal, interest_rate, tenure_months, emi, paid_months, status | many loans belong to one customer |
| `cards` | id, customer_id, masked_number, card_type, card_limit, used_amount, frozen, expiry_date | many cards belong to one customer |
| `budgets` | id, category, limit_amount, spent_amount, budget_month | separate table |
| `savings_goals` | id, name, target_amount, saved_amount, deadline | separate table |

Transaction type can be `DEPOSIT`, `WITHDRAW`, `TRANSFER_IN` or `TRANSFER_OUT`.

For cards, only masked number is stored. Full card number is never stored in my system.

One problem I faced while running the project: in budgets table I first used column name `month`. But `month` is a reserved word in H2 database, so table was not getting created and backend was failing. Then I changed the column name to `budget_month` using `@Column(name = "budget_month")` and it started working. I learned that reserved words should not be used as column names.

## API endpoints

Backend base URL is `http://localhost:8080`.

| Method | Path | What it does |
|---|---|---|
| GET | `/api/dashboard` | dashboard totals, savings rate and chart data |
| GET | `/api/customers` | list of all customers |
| GET | `/api/customers/{id}` | one customer details |
| POST | `/api/customers` | create new customer |
| DELETE | `/api/customers/{id}` | delete customer |
| GET | `/api/accounts` | list of all accounts |
| GET | `/api/accounts/{id}` | one account details |
| GET | `/api/accounts/customer/{customerId}` | accounts of one customer |
| POST | `/api/accounts` | open new account |
| POST | `/api/accounts/{id}/deposit` | deposit money |
| POST | `/api/accounts/{id}/withdraw` | withdraw money, balance is checked |
| POST | `/api/accounts/transfer` | transfer money between accounts |
| GET | `/api/transactions` | all transactions, latest first |
| GET | `/api/transactions/account/{accountId}` | transactions of one account |
| GET | `/api/loans` | list of all loans |
| POST | `/api/loans` | apply for loan, EMI is calculated automatically |
| POST | `/api/loans/calculate-emi` | only EMI calculation |
| POST | `/api/loans/{id}/pay-emi` | pay one EMI |
| GET | `/api/cards` | list of all cards |
| POST | `/api/cards` | issue new card |
| PATCH | `/api/cards/{id}/freeze` | freeze or unfreeze card |
| GET | `/api/budgets` | list of budgets |
| POST | `/api/budgets` | create budget |
| PUT | `/api/budgets/{id}` | update budget |
| GET | `/api/goals` | list of savings goals |
| POST | `/api/goals` | create savings goal |
| POST | `/api/goals/{id}/add` | add money to a goal |

Example transfer request:

```json
POST /api/accounts/transfer
{
  "fromAccountId": 1,
  "toAccountId": 2,
  "amount": 5000,
  "description": "Rent share"
}
```

If balance is not enough, backend returns error like this with status 400:

```json
{
  "timestamp": "2026-12-28T15:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Insufficient balance. Available: Rs. 2500.0"
}
```

## How to run this project on Mac

First check these are installed:

- Java 17 or above — check with `java -version`
- Maven — check with `mvn -version`. If not there, install using `brew install maven`
- Node.js 18 or above — check with `node -version`. If not there, install using `brew install node`

### Step 1: Start backend

Open terminal and run:

```bash
cd banking-financial-management-system/backend
mvn spring-boot:run
```

Wait till you see `Started BankingApplication` in terminal. After that backend is running on `http://localhost:8080`. Sample data is loaded automatically, so app will not be empty.

If you want to see database tables, open `http://localhost:8080/h2-console` in browser. JDBC URL is `jdbc:h2:mem:bankingdb`, user is `sa` and password is empty.

Do not close this terminal. Backend should keep running.

### Step 2: Start frontend

Open a second terminal window and run:

```bash
cd banking-financial-management-system/frontend
npm install
npm run dev
```

`npm install` is needed only first time. It will take 1-2 minutes.

### Step 3: Open the app

Open `http://localhost:5173` in browser. Dashboard will open with sample data.

You can try deposit, transfer, EMI calculation, freeze card and CSV download from reports page.

### If you want to use MySQL instead of H2

Right now I used H2 because it needs no installation and project runs anywhere. Data gets reset when backend restarts and sample data loads again. For demo this is fine.

To change to MySQL:

1. In `backend/pom.xml`, uncomment the `mysql-connector-j` dependency.
2. In `backend/src/main/resources/application.properties`, comment the H2 lines and uncomment the MySQL lines. Put your own MySQL password there.
3. Restart backend. Hibernate will create tables automatically.

No Java code change is needed for this because JPA handles database difference.

## Project structure

```
banking-financial-management-system/
├── README.md
├── backend/
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/aryan/banking/
│       │   ├── BankingApplication.java
│       │   ├── config/       CorsConfig, DataSeeder
│       │   ├── controller/   REST API controllers
│       │   ├── service/      BankingService, LoanService, DashboardService
│       │   ├── repository/   JPA repositories
│       │   ├── model/        Customer, Account, Transaction, Loan, Card, Budget, SavingsGoal
│       │   ├── dto/          request/response objects
│       │   └── exception/    custom exceptions and global error handler
│       └── resources/
│           └── application.properties
└── frontend/
    ├── package.json
    ├── vite.config.js
    ├── index.html
    └── src/
        ├── main.jsx
        ├── App.jsx       all pages of the app
        ├── api.js        all backend API calls in one file
        └── styles.css    styling of the app
```

## Viva questions and my answers

**Q1. What is your project?**
My project is a Banking and Financial Management System. It is a full stack project. Customer accounts, deposit, withdraw, transfer, loans with EMI, cards, budget, savings goals, dashboard charts and CSV statement — all these features are there.

**Q2. Why did you use Spring Boot?**
Spring Boot makes backend development easy. Tomcat server is inbuilt, configuration is very less, and REST APIs can be made using annotations like `@RestController`. I only had to write my logic, server setup and JSON conversion is handled by Spring Boot.

**Q3. What is REST API?**
REST is a way of making APIs using HTTP methods. GET means read data, POST means create, PUT and PATCH means update, DELETE means delete. My frontend and backend talk through REST APIs and data goes in JSON format. Because of this both sides are separate and independent.

**Q4. What is JPA? Why did you use it?**
JPA maps Java classes to database tables using annotations like `@Entity`. With Spring Data JPA I only write repository interfaces and basic queries are generated automatically. I don't need to write SQL for simple CRUD operations. Changing database also becomes easy.

**Q5. Why H2 database? What is difference from MySQL?**
H2 is in-memory database. It needs no installation, so my project runs on any laptop directly. This is good for demo. But data is lost when backend restarts. MySQL is a proper permanent database for real use. In my project, same code can work with MySQL by only changing properties file and one dependency.

**Q6. How does fund transfer work in your project?**
When transfer request comes, `BankingService.transfer()` method runs. First it checks sender balance. If balance is enough, money is debited from sender and credited to receiver. Two transaction records are saved, one `TRANSFER_OUT` and one `TRANSFER_IN`. This method has `@Transactional` annotation, so all changes happen together. If something fails in between, everything rolls back. So money will not be debited without getting credited.

**Q7. What is EMI formula?**
EMI = P × r × (1+r)^n / ((1+r)^n − 1)

Here P is principal amount, r is monthly interest rate (annual rate divided by 12 and then by 100), and n is number of months. I wrote this formula in `LoanService.calculateEmi()` method. Same method is used in EMI calculator and in loan application.

**Q8. How does frontend talk to backend?**
All API calls are written in one file, `frontend/src/api.js`. I used browser `fetch()` for calls. For example dashboard page calls `GET /api/dashboard` and shows charts using Recharts. In backend I enabled CORS for `http://localhost:5173`, otherwise browser will block the request because frontend and backend are on different ports.

**Q9. How do you handle errors like insufficient balance?**
In service layer I throw custom exceptions like `InsufficientBalanceException` and `ResourceNotFoundException`. One global handler with `@RestControllerAdvice` catches these and returns JSON error with proper status code. 400 for insufficient balance, 404 for not found. Frontend shows that message to user.

**Q10. What is difference between DTO and Entity?**
Entity is the database table class. DTO is the data shape which API sends and receives. I used DTO so that API remains clean and validation can be done, like amount should be positive. Internal database structure is also not exposed directly.

**Q11. How is card security handled?**
Only masked card number is stored, like `**** **** **** 4821`. Full card number is never saved. Card can be frozen and unfrozen anytime using `PATCH /api/cards/{id}/freeze` API.

**Q12. What improvements can be done in future?**
Login system with Spring Security and JWT can be added. Admin and customer separate roles can be made. MySQL can be used for permanent data. Email or SMS alert, auto EMI debit every month, and deployment on cloud are also possible future improvements.

## What I learned from this project

Before this project I knew frontend and backend separately, but connecting both together was new for me. I learned how REST APIs work in real project, how CORS problem comes, how JPA creates tables, and how transaction safety is maintained in transfer using `@Transactional`. Debugging also taught me many things, like the reserved word problem in database.

This project is done individually by me, Aryan Singh, as my capstone project. It covers both frontend and backend development.
