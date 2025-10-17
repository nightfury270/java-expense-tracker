import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDao {
    public void insert(Transaction t) throws SQLException {
        String sql = "INSERT INTO transactions (tx_date, category, description, amount, type) VALUES (?,?,?,?,?)";
        try (Connection c = Db.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDate(1, t.date);
            ps.setString(2, t.category);
            ps.setString(3, t.description);
            ps.setDouble(4, t.amount);
            ps.setString(5, t.type);
            ps.executeUpdate();
        }
    }

    public List<Transaction> listAll() throws SQLException {
        String sql = "SELECT id, tx_date, category, description, amount, type FROM transactions ORDER BY tx_date DESC, id DESC";
        try (Connection c = Db.get();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Transaction> out = new ArrayList<>();
            while (rs.next()) {
                out.add(new Transaction(
                    rs.getInt("id"),
                    rs.getDate("tx_date"),
                    rs.getString("category"),
                    rs.getString("description"),
                    rs.getDouble("amount"),
                    rs.getString("type")
                ));
            }
            return out;
        }
    }

    public int deleteById(int id) throws SQLException {
        String sql = "DELETE FROM transactions WHERE id=?";
        try (Connection c = Db.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    public double monthlyTotal(int year, int month, String type) throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount),0) AS total FROM transactions " +
                     "WHERE YEAR(tx_date)=? AND MONTH(tx_date)=? AND type=?";
        try (Connection c = Db.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, year);
            ps.setInt(2, month);
            ps.setString(3, type);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble("total");
                return 0.0;
            }
        }
    }
}
