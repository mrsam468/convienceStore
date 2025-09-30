package Store;

public class Mananger implements Staff{
    String name = "manager";
    public void hireCashier(){
        System.out.println(" i will be employing cashier");
    }
    public void manageInventory(){
        System.out.println("i will manage all company inventory");
    }
}
