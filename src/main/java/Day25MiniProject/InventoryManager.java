package Day25MiniProject;

import java.util.ArrayList;

public class InventoryManager {

    /*

            1. Store the products
            2. Add a product
            3. List products
            4. Find a product by name


     */

    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(String name, double price, int qty){

        products.add(new Product(name, price, qty));

        /*
        Product product = new Product(name, price, qty);

        products.add(product);
         */
    }

    public void listProducts(){
        if (products.isEmpty()){
            System.out.println("No products available.");
        }else{
            System.out.println("Available Products:");
            for (Product product : products){
                System.out.println("- "+product);
            }
        }
    }

    public Product findProductByName(String name){
        for (Product p : products){
            if (p.getName().equalsIgnoreCase(name)){ // phone, pHoNe, Phone
                return p;
            }
        }

        return null;
    }

}
