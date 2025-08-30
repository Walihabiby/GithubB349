package Day25MiniProject;

import java.util.Scanner;

public class BillingManager {

    private InventoryManager inventory;

    private Scanner scanner;

    public BillingManager(InventoryManager inventory, Scanner scanner) {
        this.inventory = inventory;
        this.scanner = scanner;
    }

    public void createBill(){

        double total = 0;
        System.out.println("Enter 'done' to finish purchase.");

        while (true){

            System.out.println("Enter product name: ");
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("done")){
                break;
            }

            Product p = inventory.findProductByName(name);
            if (p == null){
                System.out.println("Product not found");
                continue;
            }

            System.out.println("Enter quantity: ");
            int qty = scanner.nextInt();
            if (qty > p.getStock()){
                System.out.println("Insufficient stock");
                scanner.nextLine(); // To flush the scanner
                continue;
            }

            double subtotal = qty * p.getPrice();
            p.reduceStock(qty);

            total += subtotal;

            System.out.println("Added to the bill: "+p.getName()+" |"+qty+"| $"+subtotal);

            scanner.nextLine();

        }

        System.out.println("Total Amount: $"+total);

    }

}
