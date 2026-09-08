import java.util.HashMap;
import java.util.Map;

public class Cart {

    private Map<Product, Integer> products = new HashMap<>();

    public Map<Product, Integer> getProducts() {
        return products;
    }

    public void addProduct(Product product, int quantity) {
        if(products.containsKey(product)) {
            int currentQuantity = products.get(product);
            products.put(product, currentQuantity + quantity);
        } else {
            products.put(product, quantity);
        }
    }

    public int getProductCount() {
        int total = 0;
        for (Map.Entry<Product, Integer> pair : products.entrySet()) {
            total += pair.getValue();

        }
        return total;
    }

    public double getTotalPrice() {
        double totalPrice = 0;
        for (Map.Entry<Product, Integer> pair : products.entrySet()) {
            totalPrice += pair.getKey().getPrice() * pair.getValue();

        }
        return totalPrice;
    }



}
