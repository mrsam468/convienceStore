package Store;

public class Cashier implements Staff{
    String name = "Cashier";
    public void sellProduct(){
        System.out.println("hey we do sell milk will you like to buy?");
    }
    public void dispenseReceipt(){
        System.out.println("here is you receipt ");
    }
}
