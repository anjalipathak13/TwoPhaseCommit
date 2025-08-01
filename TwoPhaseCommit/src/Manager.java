import java.util.List;

public class Manager {
    private final List<TransactionResource> resources;

    public Manager(List<TransactionResource> resources) {
        this.resources = resources;
    }

   public void execute(int amount)
   {
       System.out.println("Prepare:.....");
       for(TransactionResource resource : resources)
       {
           if(!resource.prepare(amount))
           {
               System.out.println("Prepare failed");
               for(TransactionResource r: resources) {
                   r.rollback();
               }
               return;

           }
       }

       System.out.println("Commit......");
       for(TransactionResource resource : resources)
       {
           resource.commit();
       }
   }

}
