# Java Expense Tracker (Console + MySQL)

A minimal, ready-to-run **Java + JDBC (MySQL)** expense tracker you can push to GitHub.

## ✨ Features
- Add income/expense
- List transactions
- Monthly summary
- Export to CSV

## 🛠 Tech
- Java 8+
- MySQL 5.7+ / 8+
- JDBC driver (mysql-connector-j) – place the jar in a `lib/` folder or add via IDE

## ⚙️ Setup

1) **Create DB + table** (run this in MySQL):
```sql
CREATE DATABASE IF NOT EXISTS expensetracker CHARACTER SET utf8mb4;
USE expensetracker;

CREATE TABLE IF NOT EXISTS transactions (
  id INT AUTO_INCREMENT PRIMARY KEY,
  tx_date DATE NOT NULL,
  category VARCHAR(50) NOT NULL,
  description VARCHAR(255),
  amount DECIMAL(10,2) NOT NULL,
  type ENUM('INCOME','EXPENSE') NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

2) **Update DB credentials** in `src/Db.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/expensetracker";
private static final String USER = "root";
private static final String PASS = "password";
```

3) **Compile & run (terminal example):**
```bash
# from project root
mkdir -p bin
# put mysql-connector-j-8.x.x.jar under lib/ and adjust version below
javac -cp "lib/mysql-connector-j-8.4.0.jar" -d bin src/*.java
java  -cp "bin:lib/mysql-connector-j-8.4.0.jar" Main
# on Windows, classpath uses ; instead of :
java  -cp "bin;lib\mysql-connector-j-8.4.0.jar" Main
```

4) **GitHub upload**
```bash
git init
git add .
git commit -m "Expense Tracker: initial commit"
git branch -M main
git remote add origin https://github.com/YOURUSERNAME/java-expense-tracker.git
git push -u origin main
```

## 🧪 Sample
- Add a few transactions, then choose `4) Monthly summary` and `5) Export CSV`.

## 📁 Structure
```
expense-tracker/
├─ src/
│  ├─ Main.java
│  ├─ Db.java
│  ├─ Transaction.java
│  ├─ TransactionDao.java
│  └─ CsvExporter.java
├─ sql/
│  └─ schema.sql
├─ lib/            # place MySQL JDBC jar here
└─ README.md
```

---

MIT License
