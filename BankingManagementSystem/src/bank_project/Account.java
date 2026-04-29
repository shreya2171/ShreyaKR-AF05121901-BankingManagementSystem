package bank_project;
public class Account {
    int id;
    String name;
    double balance;
    String type;

    public Account(String name, double balance, String type) {
        this.name = name;
        this.balance = balance;
        this.type = type;
    }
}