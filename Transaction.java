import java.util.*;
class Transaction {
    private static Integer transactNum = 1000000;

    private final Integer transactID;
    private String amount;
    private String code;
    private final Integer originator;
    private final Integer recipient;

    Transaction(String amount, String code, Integer originator, Integer recipient) {
        this.transactID = transactNum;
        transactNum += 1;
        this.amount = amount;
        this.code = code;
        this.originator = originator;
        this.recipient = recipient;
    }

    @Override
    public String toString() {
        return "Transaction ID: %d | Dollar amount: %s | Type: %s | Originator: %d | Recipient: %d".formatted(this.transactID, this.amount, this.code, this.originator, this.recipient);
    }
}