package Store;

public class Product {
  String name = "milk";
  int price = 23;
 private int quantity;
 public void reduceQuantity(){
      System.out.println("would you like to reduce the quantity of prodects?");
  }
public void setQuantity(int quantity){
      this.quantity = quantity;
}
public int getQuantity(){
      return quantity;
}
}
