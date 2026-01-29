package ru.core.service;

import ru.core.model.CartItem;
import ru.core.model.CatalogItem;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;


public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public void addProductToCart(Scanner scanner, Catalog catalog) {
        catalog.showCatalog();

        System.out.print("Введите Id товара: ");
        String idInput = scanner.nextLine().trim();
        int id = parseCorrectInt(idInput, "Id товара");

        var itemOpt = catalog.findItemById(id);
        if (itemOpt.isEmpty()) {
            throw new NoSuchElementException(String.format("Товар с Id %d не найден", id));
        }

        System.out.print("Введите количество: ");
        String qtyInput = scanner.nextLine().trim();
        int quantity = parseCorrectInt(qtyInput, "Количество");

        addItem(itemOpt.get(), quantity);
        System.out.println("Товар добавлен в корзину!\n");
    }

    private int parseCorrectInt(String input, String fieldName) {
        long value;
        try {
            value = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    String.format("%s не может превышать значение %d", fieldName, Integer.MAX_VALUE)
            );
        }

        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " должно быть больше 0");
        }

        return (int) value;
    }

    public void addItem(CatalogItem catalogItem, int quantity) {
        // Поиск товара по Id
        var existing = items.stream()
                .filter(item -> item.getId() == catalogItem.getId())
                .findFirst();

        // Увеличиваем количество товаров в корзине
        if (existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + quantity);
        } else {
            items.add(new CartItem(catalogItem, quantity));
        }
    }

    public void showCarts() {
        if (items.isEmpty()) {
            System.out.println("Корзина пуста\n");
            return;
        }

        System.out.println("\n--- КОРЗИНА ---");
        double total = 0.0;
        for (CartItem item : items) {
            double itemTotal = item.getPrice() * item.getQuantity();
            System.out.printf(
                    "Id: %d\t%s\t%.2f руб. × %d = %.2f руб.\n",
                    item.getId(),
                    item.getName(),
                    item.getPrice(),
                    item.getQuantity(),
                    itemTotal
            );
            total += itemTotal;
        }
        System.out.printf("ИТОГО: %.2f руб.\n", total);
        System.out.println("----------------------\n");
    }
}