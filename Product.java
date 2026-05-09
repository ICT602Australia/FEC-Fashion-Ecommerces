package model;

/**
 * Product - represents a fashion product in the FEC platform.
 * Linked to Category and Inventory (FR3, FR9, FR10)
 */
public class Product {

    private String productId;
    private String name;
    private String description;
    private double price;
    private Category category;
    private Inventory inventory;
    private String sellerId;

    // Constructor
    public Product(String productId, String name, String description,
                   double price, Category category, String sellerId, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.sellerId = sellerId;
        this.inventory = new Inventory(productId, stockQuantity);
    }

    // Getters
    public String getProductId()    { return productId; }
    public String getName()         { return name; }
    public String getDescription()  { return description; }
    public double getPrice()        { return price; }
    public Category getCategory()   { return category; }
    public Inventory getInventory() { return inventory; }
    public String getSellerId()     { return sellerId; }

    // Setters
    public void setPrice(double price)          { this.price = price; }
    public void setDescription(String desc)     { this.description = desc; }

    @Override
    public String toString() {
        return "[" + productId + "] " + name +
                " | $" + price +
                " | Category: " + category.getCategoryName() +
                " | Stock: " + inventory.getStockQuantity();
    }
}