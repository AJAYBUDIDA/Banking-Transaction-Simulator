import java.io.FileWriter;
import java.io.IOException;

public class TransactionFileUtil {

    public static void saveTransaction(int accNo, String data) {
        try {
            FileWriter fw = new FileWriter("transactions_" + accNo + ".txt", true);
            fw.write(data + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("File error occurred.");
        }
    }
}
