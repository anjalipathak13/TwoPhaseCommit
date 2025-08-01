public class Account {
    public int id;
    public String name;
    public int balance;


    public Account(int id, String name,int balance)
    {
        this.id=id;
        this.name=name;
        this.balance=balance;
    }

    @Override
    public String toString() {
        return "Account{id=" + id + ", name='" + name + "', balance=" + balance + "}";
    }
}
