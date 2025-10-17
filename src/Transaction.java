public class Transaction {
    public int id;
    public java.sql.Date date;
    public String category;
    public String description;
    public double amount;
    public String type; // INCOME or EXPENSE

    public Transaction(int id, java.sql.Date date, String category, String description, double amount, String type) {
        this.id = id;
        this.date = date;
        this.category = category;
        this.description = description;
        this.amount = amount;
        this.type = type;
    }

    public Transaction(java.sql.Date date, String category, String description, double amount, String type) {
        this(-1, date, category, description, amount, type);
    }

    @Override
    public String toString() {
        return String.format("#%d %s | %s | %s | %.2f | %s", id, date, category, description, amount, type);
    }
}
