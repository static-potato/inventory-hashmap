package moe.kimu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

public final class Inventory {
    private String companyName;
    private HashMap<String, Product> inventory;

    public Inventory(String companyName) {
        this.companyName = companyName;
        this.inventory = new HashMap<>();
    }

    public String getCompanyName() {
        return this.companyName;
    }

    // O(1)
    public void put(String key, Product product) {
        this.inventory.put(key, product);
    }

    // O(1)
    public void remove(String key) {
        if (this.inventory.remove(key) == null)
            System.out.println("Error deleting `" + key + "` as it didn't exist.");
    }

    // O(1)
    public Product get(String key) {
        return this.inventory.get(key);
    }

    // O(n)
    public List<Product> findByCategory(Category category) {
        List<Product> matches = new ArrayList<>();
        for (Product product : this.inventory.values())
            if (product.getCategory() == category)
                matches.add(product);

        return matches;
    }

    // O(n)
    public void list() {
        int i = 0;
        for (Entry<String, Product> product : this.inventory.entrySet()) {
            System.out.println((i == 0 ? "┏" : "┣") + "━━ " + product.getKey() + " ━━━━━");
            System.out.printf("┃ Nombre: %s\n", product.getValue().getName());
            System.out.printf("┃ Código: %s\n", product.getValue().getCode());
            System.out.printf("┃ Categoría: %s\n", product.getValue().getCategory().toString());
            System.out.printf("┃ Precio: %f\n", product.getValue().getPrice());
            System.out.printf("┃ Stock: %d\n", product.getValue().getStock());
            i++;
        }
    }

    // O(n)
    public float totalCategoryValue(Category category) {
        float total = 0;
        for (Product product : this.inventory.values())
            if (product.getCategory() == category)
                total += product.totalValue();

        return total;
    }

    // O(n)
    public float totalValue() {
        float total = 0;
        for (Product pd : this.inventory.values())
            total += pd.totalValue();

        return total;
    }
}
