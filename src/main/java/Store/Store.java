package Store;

public class Store {
    public static void main(String[] args){
        Product product = new Product();
        String name = product.name;
        product.setQuantity(23);

        System.out.println("you want to buy "+name + " and you wnat "+product.getQuantity());
        product.reduceQuantity();

        Mananger manager = new Mananger();
        manager.manageInventory();
        manager.hireCashier();
        String staffName = manager.name;
        System.out.println("i am the "+staffName);

        Cashier cashier = new Cashier();
        cashier.dispenseReceipt();
        cashier.sellProduct();
        String StaffName = cashier.name;
        System.out.println(staffName);

        Customer customer = new Customer();
        String prodName = customer.prodName;
        System.out.println("i want to buy "+prodName);
    }
}
