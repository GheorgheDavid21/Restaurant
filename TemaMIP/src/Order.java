
import java.util.HashMap;


public class Order {
    HashMap<Product, Integer> products;
    public Order() {
        products = new HashMap<>();
    }
    public void addProduct(Product product, int quantity) {
        products.put(product, products.getOrDefault(product, 0) + quantity);
    }

    
    private class HappyHourDiscount implements Discount{
        private double discountRate;

        public HappyHourDiscount(double discountRate) {
            this.discountRate = discountRate;
        }

        @Override
        public double applyDiscount(Order order) {
            double total = 0.0;
            for (Product product : order.products.keySet()) {
                int quantity = order.products.get(product);
                if(product instanceof Drink) {
                    total += product.getPrice() * quantity* (1 - discountRate);
                }
                else{
                    total += product.getPrice() * quantity;
                }
                System.out.println(quantity + "x " + product.getName());
            }
            return total;
        }
    }
    public double applyHappyHourDiscount(double discountRate) {
        Discount discount = new HappyHourDiscount(discountRate);
        double totalWithDiscount = discount.applyDiscount(this);
        return totalWithDiscount;

    }

}
