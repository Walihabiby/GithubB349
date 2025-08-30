package Day25MiniProject;

public class Product {

    /*

            POJO Class
            ----
            1. Variables/Fields
            2. Constructor
            3. Getters & Setters
            4. toString

     */

    private String name;

    private double price;

    private int stock; // quantity

    // new Product("Phone", 1234, 50)
    public Product(String name, double price, int stock) {
        this.price = price;
        this.name = name;
        this.stock = stock;
    }


    public void reduceStock(int qty){
        this.stock -= qty; // this.stock = this.stock - qty;
    }


    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // Setters would be used to change any existing values


    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                '}';
    }
}
