package ru.core.model;

public class CartItem extends CatalogItem {
    private int quantity;

    public CartItem(CatalogItem item, int quantity) {
        super(item.getId(), item.getName(), item.getPrice(), item.getDescription());
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть больше 0");
        }
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть больше 0");
        }
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return getPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format(
                "Id: %d\t%s\t%.2f руб. × %d = %.2f руб.",
                getId(), getName(), getPrice(), quantity, getTotalPrice()
        );
    }
}