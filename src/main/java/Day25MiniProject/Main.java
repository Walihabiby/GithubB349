package Day25MiniProject;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InventoryManager inventory = new InventoryManager();

        BillingManager billing = new BillingManager(inventory, sc);

        while (true){

            System.out.println("\n----- MINI SHOP -----");
            System.out.println("1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Buy Products");
            System.out.println("4. Exit");
            System.out.println("Select an option: ");
            int option = sc.nextInt();

            sc.nextLine(); // Flush newline after number input

            switch (option){

                case 1:
                    System.out.println("Enter product name: ");
                    String name = sc.nextLine();

                    System.out.println("Enter the product price: ");
                    double price = sc.nextDouble();

                    System.out.println("Enter the product quantity: ");
                    int quantity = sc.nextInt();

                    inventory.addProduct(name, price, quantity);
                    System.out.println("Product has been added successfully.");
                    break;
                case 2:
                    inventory.listProducts();
                    break;
                case 3:
                    billing.createBill();
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");

            }

        }

    }
}
