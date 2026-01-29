package ru.core.model;

public class CatalogItem {
    private final int id;
    private final String name;
    private final double price;
    private final String description;

    public CatalogItem(int id, String name, double price, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return String.format("Id: %d\t%s\t%.2f руб.\t%s", id, name, price, description);
    }
}
