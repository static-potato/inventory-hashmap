package moe.kimu;

public class Product {
    private final int code;
    private String name;
    private float price;
    private Category category;
    private int stock;

    public Product(int code, String name, float price, Category category, int stock) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.category = category;
        this.stock = stock;
    }

    public int getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public float getPrice() {
        return this.price;
    }

    public void setPrice(float newPrice) {
        this.price = newPrice;
    }

    public Category getCategory() {
        return this.category;
    }

    public void setCategory(Category newCategory) {
        this.category = newCategory;
    }

    public int getStock() {
        return this.stock;
    }

    public float totalValue() {
        return this.stock * this.price;
    }

    public int sell(int quantity) {
        if (quantity > 0 && quantity <= this.stock)
            this.stock -= quantity;
        else
            System.out.println("Cannot sell `" + quantity + "`. Available stock is `" + this.stock + "`.");

        return this.stock;
    }

    public int sell() {
        if (this.stock > 0)
            this.stock--;
        else
            System.out.println("Cannot sell as stock is 0.");

        return this.stock;
    }

    public int restock(int quantity) {
        if (quantity < 0)
            System.out.println("Cannot restock a negative number.");
        else
            this.stock += quantity;

        return this.stock;
    }

    public int restock() {
        return ++this.stock;
    }

    @Override
    public String toString() {
        return "Nombre: " + this.getName()
                + "\nCódigo: " + this.getCode()
                + "Categoría: " + this.category.toString()
                + "\nPrecio: " + this.getPrice()
                + "\nStock: " + this.category + "\n";
    }
}
