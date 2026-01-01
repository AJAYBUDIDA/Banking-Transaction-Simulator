import java.io.*;
import java.util.HashMap;

public class FileUtil {

    private static final String FILE_NAME = "accounts.dat";

    public static void saveAccounts(HashMap<Integer, Account> accounts) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving accounts");
        }
    }

    @SuppressWarnings("unchecked")
    public static HashMap<Integer, Account> loadAccounts() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new HashMap<>();

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (HashMap<Integer, Account>) ois.readObject();
        } catch (Exception e) {
            return new HashMap<>();
        }
    }
}
