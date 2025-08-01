import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<Integer,Account> db1=new HashMap<>();
        Map<Integer,Account> db2=new HashMap<>();

        db1.put(1,new Account(1,"a",1000));
        db2.put(2,new Account(2,"b",500));

        System.out.println("before any trans..");
        System.out.println(db1.get(1));
        System.out.println(db2.get(2));

        MapResource debitA = new MapResource(db1, 1 , true);
        MapResource debitB = new MapResource(db2, 2 , false);

        Manager manager = new Manager(Arrays.asList(debitA,debitB));
        int amount=100;
        manager.execute(amount);
        System.out.println("after the trans....");
        System.out.println(db1.get(1));
        System.out.println(db2.get(2));

    }
}