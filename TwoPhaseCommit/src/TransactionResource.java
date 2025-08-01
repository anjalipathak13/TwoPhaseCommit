public interface TransactionResource {
    boolean prepare(int amount);
    void commit();
    void rollback();
}
