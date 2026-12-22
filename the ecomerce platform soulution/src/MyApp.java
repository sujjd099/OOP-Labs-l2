public class MyApp{
    public static void main(String[] args) {
        // 1. Create the objects
        Customer customer = new Customer("Ali");
        Product laptop = new Product(101, "Gaming Laptop", 1200.0, "16GB RAM, 512GB SSD", 3);

        System.out.println("Welcome, " + customer.getName() + "!");
        System.out.println("Product: " + laptop.getName() + " | Initial Stock: " + laptop.getStockQuantity());
        System.out.println("--------------------------------------------------");

        // 2. Test a VALID purchase (3 in stock, buying 2 -> should succeed)
        laptop.addToCart(2);

        // 3. Test an INVALID purchase (1 left, trying to buy 5 -> should be blocked)
        laptop.addToCart(5);

        // 4. Test an INVALID restock (negative number -> should be blocked)
        laptop.restock(-10);

        // 5. Test a VALID restock (adding 10 units -> should succeed)
        laptop.restock(10);

        // 6. Retry the purchase now that stock is available (11 in stock, buying 5 -> should succeed)
        laptop.addToCart(5);
    }
}