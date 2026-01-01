import java.io.Serializable;
import java.time.LocalDateTime;

public class Transaction implements Serializable {

    private static final long serialVersionUID = 1L;

    private String type;
    private double amount;
    private LocalDateTime dateTime;

    public Transaction(String type, double amount, LocalDateTime dateTime) {
        this.type = type;
        this.amount = amount;
        this.dateTime = dateTime;
    }

    @Override
    public String toString() {
        return type + " | Amount: Rs." + amount + " | Date: " + dateTime;
    }
}
