import java.util.Map;
public class MapResource implements TransactionResource {
    private final Map<Integer,Account> database;
    private final int accountId;
    private final boolean isDebit;
    private int amount;
    private boolean prepared=false;

    public MapResource(Map<Integer,Account> database, int accountId, boolean isDebit)
    {
        this.database = database;
        this.accountId = accountId;
        this.isDebit = isDebit;
    }

    @Override
    public boolean prepare(int amount)
    {
        this.amount=amount;
        Account acc= database.get(accountId);
        if(acc==null)return false;

        if(isDebit && acc.balance<amount)
        {
            System.out.println("Prepare failed: less amount");
            return false;
        }
        prepared = true;
        System.out.println("prepare done for " + (isDebit?"Debit":"Credit") );
        return true;
    }

    @Override
    public void commit()
    {
    if(!prepared)return;

    Account acc = database.get(accountId);
    int amt = isDebit ? -amount: amount;
    acc.balance+=amt;
        System.out.println("Comitted");
    }

    @Override
    public void rollback()
    {
        System.out.println("Rollback");
    }
}
