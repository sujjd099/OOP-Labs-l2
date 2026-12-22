public class Product {
    // 'final' locks the product code so it can NEVER be changed after creation
    private final int code;
    private String name;
    private double price;
    private String description;
    private int stockQuantity;

    public Product(int code, String name, double price, String description, int stockQuantity) {
        this.code = code;
        this.name = name;
        // Protect initial price and stock from invalid negative values
        this.price = (price >= 0) ? price : 0.0;
        this.stockQuantity = (stockQuantity >= 0) ? stockQuantity : 0;
        this.description = description;
    }

    // --- GETTERS (Read-only access) ---
    public int getCode() { return this.code; }
    public String getName() { return this.name; }
    public double getPrice() { return this.price; }
    public String getDescription() { return this.description; }
    public int getStockQuantity() { return this.stockQuantity; }

    // --- DOMAIN ACTION METHODS (No raw setStockQuantity() setter!) ---

    // Action 1: Manager restocks the product
    public boolean restock(int incomingQty) {
        if (incomingQty <= 0) {
            System.out.println("Error: Restock quantity must be positive.");
            return false; // Reject invalid action
        }
        this.stockQuantity += incomingQty;
        System.out.println("Restock successful! New stock for " + this.name + ": " + this.stockQuantity);
        return true;
    }

    // Action 2: Customer buys / adds product to cart
    public boolean addToCart(int requestedQty) {
        if (requestedQty <= 0) {
            System.out.println("Error: Requested quantity must be at least 1.");
            return false;
        }
        if (requestedQty > this.stockQuantity) {
            System.out.println("Out of stock! Requested " + requestedQty + ", but only " + this.stockQuantity + " left.");
            return false; // Protects stock from becoming negative
        }
        this.stockQuantity -= requestedQty;
        System.out.println("Added " + requestedQty + "x " + this.name + " to cart. Remaining stock: " + this.stockQuantity);
        return true;
    }

    // Action 3: Safely update the price
    public boolean updatePrice(double newPrice) {
        if (newPrice < 0) {
            System.out.println("Error: Price cannot be negative.");
            return false;
        }
        this.price = newPrice;
        return true;
    }
}
