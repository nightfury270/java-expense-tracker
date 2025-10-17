import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class CsvExporter {
    public static void exportAll(String path) throws SQLException, IOException {
        TransactionDao dao = new TransactionDao();
        List<Transaction> list = dao.listAll();
        try (FileWriter fw = new FileWriter(path)) {
            fw.write("id,date,category,description,amount,type\n");
            for (Transaction t : list) {
                // escape commas in description
                String desc = t.description == null ? "" : t.description.replace("\"","\"\"");
                fw.write(String.format("%d,%s,%s,\"%s\",%.2f,%s\n",
                        t.id, t.date.toString(), t.category, desc, t.amount, t.type));
            }
        }
    }
}
