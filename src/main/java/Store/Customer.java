package Store;


public class Customer {
   String prodName = "milk";
   String cart = "to cart";

   public void addProductToCart(){
       System.out.println("i want to add "+prodName + cart);
   }
   public void checkOut(){
       System.out.println("i am out");
   }
}
