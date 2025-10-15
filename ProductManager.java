public class ProductManager {
    public static void main(String[] args) {
        System.out.println("Hello, Product Manager!");
        
    }
    //new method new commit will add .
    public double calculateDiscount(double price, double percent) {
        return price - (price * percent / 100);
    }
}
