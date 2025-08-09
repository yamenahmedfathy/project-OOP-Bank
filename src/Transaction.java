public class Transaction {
    private static int transactionId = 1000 ;
    private String type;
    private double amount;
    //private static int accountNumber;
    Account account;
    public Transaction(String type, double amount) {
        this.transactionId++;
        this.type = type;
        this.amount = amount;
    }
    public String getDetails() {
        return "ID: " + transactionId + ", Type: " + type + ", Amount: $" + amount;// + ", Account: " + accountNumber;
    }
    public String toFileString() {
        return transactionId + "," + type + "," + amount ;//+ "," + accountNumber;
    }
}