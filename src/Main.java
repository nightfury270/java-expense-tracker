import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final TransactionDao dao = new TransactionDao();

    public static void main(String[] args) {
        System.out.println("=== Java Expense Tracker ===");
        while (true) {
            menu();
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1": add(); break;
                    case "2": list(); break;
                    case "3": delete(); break;
                    case "4": summary(); break;
                    case "5": exportCsv(); break;
                    case "0": System.out.println("Goodbye!"); return;
                    default: System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void menu() {
        System.out.println();
        System.out.println("1) Add transaction");
        System.out.println("2) List transactions");
        System.out.println("3) Delete transaction by ID");
        System.out.println("4) Monthly summary");
        System.out.println("5) Export CSV");
        System.out.println("0) Exit");
        System.out.print("Choose: ");
    }

    private static void add() throws SQLException {
        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate ld = LocalDate.parse(sc.nextLine().trim());
        System.out.print("Type (INCOME/EXPENSE): ");
        String type = sc.nextLine().trim().toUpperCase();
        System.out.print("Category (e.g., Food, Rent, Salary): ");
        String cat = sc.nextLine().trim();
        System.out.print("Description: ");
        String desc = sc.nextLine().trim();
        System.out.print("Amount: ");
        double amt = Double.parseDouble(sc.nextLine().trim());

        Transaction t = new Transaction(Date.valueOf(ld), cat, desc, amt, type);
        dao.insert(t);
        System.out.println("Saved.");
    }

    private static void list() throws SQLException {
        List<Transaction> list = dao.listAll();
        if (list.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (Transaction t : list) System.out.println(t);
    }

    private static void delete() throws SQLException {
        System.out.print("Enter ID to delete: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        int n = dao.deleteById(id);
        System.out.println(n > 0 ? "Deleted." : "Not found.");
    }

    private static void summary() throws SQLException {
        System.out.print("Year (YYYY): ");
        int y = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Month (1-12): ");
        int m = Integer.parseInt(sc.nextLine().trim());
        double income = dao.monthlyTotal(y, m, "INCOME");
        double expense = dao.monthlyTotal(y, m, "EXPENSE");
        double net = income - expense;
        System.out.printf("Income:  %.2f%nExpense: %.2f%nNet:     %.2f%n", income, expense, net);
    }

    private static void exportCsv() throws Exception {
        System.out.print("Path to save CSV (e.g., report.csv): ");
        String path = sc.nextLine().trim();
        CsvExporter.exportAll(path);
        System.out.println("Exported to " + path);
    }
}
