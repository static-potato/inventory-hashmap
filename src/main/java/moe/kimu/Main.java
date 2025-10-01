package moe.kimu;

public class Main {
    public static void main(String[] args) {
        Inventory inv = new Inventory("KimuWare");
        inv.put("iPhone 17", new Product(1, "iPhone 17", 999, Category.Phones, 30));
        inv.put("HP Omen 15", new Product(2, "HP Omen 15", 500, Category.Laptops, 20));
        inv.put("Macbook Pro 2020", new Product(3, "Macbook Pro 2020", 1100, Category.Laptops, 16));
        inv.put("Ugreen Charger 65W", new Product(4, "Ugreen Charger 65W", 40, Category.Accesories, 43));
        inv.put("Pulsar X2 V2", new Product(5, "Pulsar X2 V2", 80, Category.Periferals, 24));
        inv.put("Mi Mix 2s", new Product(6, "Mi Mix 2s", 250, Category.Phones, 12));
        inv.put("Ugreen Revodok", new Product(7, "Ugreen Revodok", 20, Category.Accesories, 31));

        inv.list();
    }
}
