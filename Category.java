package model;

/**
 * Category - represents product categories.
 * e.g., Clothing, Footwear, Accessories (FR3)
 */
public class Category {

    private String categoryId;
    private String categoryName;

    // Constructor
    public Category(String categoryId, String categoryName) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
    }

    // Getters
    public String getCategoryId() { return categoryId; }
    public String getCategoryName() { return categoryName; }

    @Override
    public String toString() {
        return categoryId + " - " + categoryName;
    }
}